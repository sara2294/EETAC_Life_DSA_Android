package edu.upc.dsa.eetaclife;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

import java.util.List;

import edu.upc.dsa.eetaclife.api.ApiErrors;
import edu.upc.dsa.eetaclife.api.RetrofitClient;
import edu.upc.dsa.eetaclife.api.StudentProfileSource;
import edu.upc.dsa.eetaclife.models.Badge;
import edu.upc.dsa.eetaclife.models.User;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BadgesActivity extends AppCompatActivity {

    private LinearLayout badgesContainer;
    private TextView tvBadgesStatus;
    private Call<User> profileCall;
    private Call<List<Badge>> badgesCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_badges);

        badgesContainer = findViewById(R.id.badgesContainer);
        tvBadgesStatus = findViewById(R.id.tvBadgesStatus);

        findViewById(R.id.btnBadgesBack).setOnClickListener(v -> finish());

        loadCurrentUserAndBadges();
    }

    private void loadCurrentUserAndBadges() {
        tvBadgesStatus.setText("Cargando insignias...");
        profileCall = StudentProfileSource.load(this, new StudentProfileSource.Listener() {
            @Override
            public void onLoaded(User user) {
                loadBadges(user.getUsername());
            }

            @Override
            public void onError(String message) {
                tvBadgesStatus.setText(message);
            }
        });
    }

    private void loadBadges(String username) {
        badgesCall = RetrofitClient.getApiService().getUserBadges(username);
        badgesCall.enqueue(new Callback<List<Badge>>() {
            @Override
            public void onResponse(Call<List<Badge>> call, Response<List<Badge>> response) {
                if (!response.isSuccessful()) {
                    tvBadgesStatus.setText(ApiErrors.describe(BadgesActivity.this, response));
                    return;
                }
                if (response.body() == null || response.body().isEmpty()) {
                    tvBadgesStatus.setText("Este usuario no tiene insignias.");
                    return;
                }

                renderBadges(response.body());
            }

            @Override
            public void onFailure(Call<List<Badge>> call, Throwable t) {
                if (!call.isCanceled()) {
                    tvBadgesStatus.setText(R.string.error_connection);
                }
            }
        });
    }

    private void renderBadges(List<Badge> badges) {
        badgesContainer.removeAllViews();
        tvBadgesStatus.setText("");

        for (Badge badge : badges) {
            View row = LayoutInflater.from(this).inflate(R.layout.item_badge, badgesContainer, false);

            TextView tvName = row.findViewById(R.id.tvBadgeName);
            ImageView ivAvatar = row.findViewById(R.id.ivBadgeAvatar);

            tvName.setText(badge.getName());
            if (badge.getAvatar() != null && !badge.getAvatar().isEmpty()) {
                Picasso.get().load(badge.getAvatar()).into(ivAvatar);
            }

            badgesContainer.addView(row);
        }
    }

    @Override
    protected void onDestroy() {
        if (profileCall != null) {
            profileCall.cancel();
        }
        if (badgesCall != null) {
            badgesCall.cancel();
        }
        super.onDestroy();
    }
}