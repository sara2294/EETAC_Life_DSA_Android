package edu.upc.dsa.eetaclife;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import edu.upc.dsa.eetaclife.api.ApiErrors;
import edu.upc.dsa.eetaclife.api.RetrofitClient;
import edu.upc.dsa.eetaclife.models.Badge;
import edu.upc.dsa.eetaclife.session.SessionStore;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BadgesActivity extends AppCompatActivity {

    private LinearLayout badgesContainer;
    private TextView tvBadgesStatus;
    private Call<List<Badge>> catalogCall;
    private Call<List<Badge>> unlockedCall;

    private List<Badge> catalogBadges;
    private List<Badge> unlockedBadges;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_badges);

        badgesContainer = findViewById(R.id.badgesContainer);
        tvBadgesStatus = findViewById(R.id.tvBadgesStatus);

        findViewById(R.id.btnBadgesBack).setOnClickListener(v -> finish());

        loadBadgesData();
    }

    private void loadBadgesData() {
        String authHeader = SessionStore.authorizationHeader(this);
        if (authHeader == null) {
            SessionStore.signOut(this);
            return;
        }

        tvBadgesStatus.setText("Cargando insignias...");
        catalogBadges = null;
        unlockedBadges = null;

        catalogCall = RetrofitClient.getApiService().getBadgesCatalog();
        catalogCall.enqueue(new Callback<List<Badge>>() {
            @Override
            public void onResponse(Call<List<Badge>> call, Response<List<Badge>> response) {
                if (call.isCanceled()) {
                    return;
                }
                if (!response.isSuccessful() || response.body() == null) {
                    tvBadgesStatus.setText(ApiErrors.describe(BadgesActivity.this, response));
                    return;
                }
                catalogBadges = response.body();
                tryRenderBoth();
            }

            @Override
            public void onFailure(Call<List<Badge>> call, Throwable t) {
                if (!call.isCanceled()) {
                    tvBadgesStatus.setText(R.string.error_connection);
                }
            }
        });

        unlockedCall = RetrofitClient.getApiService().getMyBadges(authHeader);
        unlockedCall.enqueue(new Callback<List<Badge>>() {
            @Override
            public void onResponse(Call<List<Badge>> call, Response<List<Badge>> response) {
                if (call.isCanceled()) {
                    return;
                }
                if (response.code() == 401) {
                    SessionStore.signOut(BadgesActivity.this);
                    return;
                }
                if (!response.isSuccessful() || response.body() == null) {
                    tvBadgesStatus.setText(ApiErrors.describe(BadgesActivity.this, response));
                    return;
                }
                unlockedBadges = response.body();
                tryRenderBoth();
            }

            @Override
            public void onFailure(Call<List<Badge>> call, Throwable t) {
                if (!call.isCanceled()) {
                    tvBadgesStatus.setText(R.string.error_connection);
                }
            }
        });
    }

    private void tryRenderBoth() {
        if (catalogBadges == null || unlockedBadges == null) {
            return;
        }
        if (catalogBadges.isEmpty()) {
            tvBadgesStatus.setText("No hay insignias disponibles.");
            return;
        }

        Set<String> unlockedCodes = new HashSet<>();
        for (Badge b : unlockedBadges) {
            if (b.getCode() != null) {
                unlockedCodes.add(b.getCode());
            }
        }

        renderBadges(catalogBadges, unlockedCodes);
    }

    private void renderBadges(List<Badge> catalog, Set<String> unlockedCodes) {
        badgesContainer.removeAllViews();
        tvBadgesStatus.setText("");

        for (Badge badge : catalog) {
            View row = LayoutInflater.from(this).inflate(R.layout.item_badge, badgesContainer, false);

            TextView tvName = row.findViewById(R.id.tvBadgeName);
            ImageView ivAvatar = row.findViewById(R.id.ivBadgeAvatar);

            boolean isUnlocked = badge.getCode() != null && unlockedCodes.contains(badge.getCode());

            tvName.setText(badge.getName());
            if (isUnlocked) {
                tvName.setTypeface(null, Typeface.NORMAL);
                row.setAlpha(1.0f);
            } else {
                // Bloquejada: en negreta tal com volies
                tvName.setTypeface(null, Typeface.BOLD);
                row.setAlpha(0.65f);
            }

            if (badge.getAvatar() != null && !badge.getAvatar().isEmpty()) {
                Picasso.get().load(badge.getAvatar()).into(ivAvatar);
            }

            badgesContainer.addView(row);
        }
    }

    @Override
    protected void onDestroy() {
        if (catalogCall != null) {
            catalogCall.cancel();
        }
        if (unlockedCall != null) {
            unlockedCall.cancel();
        }
        super.onDestroy();
    }
}