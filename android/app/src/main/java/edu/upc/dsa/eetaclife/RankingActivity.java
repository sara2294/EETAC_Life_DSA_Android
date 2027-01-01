package edu.upc.dsa.eetaclife;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import edu.upc.dsa.eetaclife.api.ApiErrors;
import edu.upc.dsa.eetaclife.api.RetrofitClient;
import edu.upc.dsa.eetaclife.models.RankingDTO;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RankingActivity extends AppCompatActivity {

    private LinearLayout graduatedContainer;
    private LinearLayout inProgressContainer;
    private TextView tvRankingStatus;
    private Call<List<RankingDTO>> rankingCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ranking);

        graduatedContainer = findViewById(R.id.graduatedContainer);
        inProgressContainer = findViewById(R.id.inProgressContainer);
        tvRankingStatus = findViewById(R.id.tvRankingStatus);

        findViewById(R.id.btnRankingBack).setOnClickListener(v -> finish());

        loadRankingData();
    }

    private void loadRankingData() {
        tvRankingStatus.setText("Loading ranking...");

        rankingCall = RetrofitClient.getApiService().getRanking();
        rankingCall.enqueue(new Callback<List<RankingDTO>>() {
            @Override
            public void onResponse(Call<List<RankingDTO>> call, Response<List<RankingDTO>> response) {
                if (call.isCanceled()) {
                    return;
                }
                if (!response.isSuccessful() || response.body() == null) {
                    tvRankingStatus.setText(ApiErrors.describe(RankingActivity.this, response));
                    return;
                }
                renderRanking(response.body());
            }

            @Override
            public void onFailure(Call<List<RankingDTO>> call, Throwable t) {
                if (!call.isCanceled()) {
                    tvRankingStatus.setText(R.string.error_connection);
                }
            }
        });
    }

    private void renderRanking(List<RankingDTO> entries) {
        graduatedContainer.removeAllViews();
        inProgressContainer.removeAllViews();
        tvRankingStatus.setText("");

        LayoutInflater inflater = LayoutInflater.from(this);
        int gradTotal = 0;
        for (RankingDTO entry : entries) {
            if (entry.isGraduated()) {
                gradTotal++;
            }
        }

        int gradRemaining = gradTotal;
        int progCount = 0;

        for (RankingDTO entry : entries) {
            LinearLayout container = entry.isGraduated() ? graduatedContainer : inProgressContainer;
            View row = inflater.inflate(R.layout.item_ranking, container, false);

            TextView tvPos = row.findViewById(R.id.tvRankingPos);
            TextView tvLine = row.findViewById(R.id.tvRankingLine);
            TextView tvSub = row.findViewById(R.id.tvRankingSub);

            tvLine.setText(entry.getUsername());

            if (entry.isGraduated()) {
                tvPos.setText("#" + gradRemaining);
                gradRemaining--;

                String date = (entry.getGraduationDate() != null && !entry.getGraduationDate().isEmpty())
                        ? entry.getGraduationDate()
                        : "sin fecha";
                tvSub.setText("Graduated · " + date);
            } else {
                progCount++;
                int rank = entry.getRank();
                if (rank == 1) {
                    tvPos.setText("🥇");
                } else if (rank == 2) {
                    tvPos.setText("🥈");
                } else if (rank == 3) {
                    tvPos.setText("🥉");
                } else {
                    tvPos.setText("#" + rank);
                }
                tvSub.setText(entry.getEcts() + " ECTS · " + entry.getCoins() + " coins");
            }

            container.addView(row);
        }

        if (progCount == 0) {
            View empty = inflater.inflate(R.layout.item_ranking, inProgressContainer, false);
            ((TextView) empty.findViewById(R.id.tvRankingPos)).setText("-");
            ((TextView) empty.findViewById(R.id.tvRankingLine)).setText("No students in progress");
            ((TextView) empty.findViewById(R.id.tvRankingSub)).setText("");
            inProgressContainer.addView(empty);
        }

        if (gradTotal == 0) {
            View empty = inflater.inflate(R.layout.item_ranking, graduatedContainer, false);
            ((TextView) empty.findViewById(R.id.tvRankingPos)).setText("-");
            ((TextView) empty.findViewById(R.id.tvRankingLine)).setText("No graduated students yet");
            ((TextView) empty.findViewById(R.id.tvRankingSub)).setText("");
            graduatedContainer.addView(empty);
        }
    }



    @Override
    protected void onDestroy() {
        if (rankingCall != null) {
            rankingCall.cancel();
        }
        super.onDestroy();
    }
}