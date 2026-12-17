package edu.upc.dsa.eetaclife;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import edu.upc.dsa.eetaclife.api.RetrofitClient;
import edu.upc.dsa.eetaclife.models.Question;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class QuestionActivity extends AppCompatActivity {

    private EditText etDate, etTitle, etMessage, etSender;
    private Button btnSendQuestion, btnQuestionBack;
    private View loadingOverlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        etDate = findViewById(R.id.etQuestionDate);
        etTitle = findViewById(R.id.etQuestionTitle);
        etMessage = findViewById(R.id.etQuestionMessage);
        etSender = findViewById(R.id.etQuestionSender);
        btnSendQuestion = findViewById(R.id.btnSendQuestion);
        btnQuestionBack = findViewById(R.id.btnQuestionBack);
        loadingOverlay = findViewById(R.id.loadingOverlay);

        btnSendQuestion.setOnClickListener(v -> sendQuestion());

        btnQuestionBack.setOnClickListener(v -> finish());
    }

    private void setLoading(boolean loading) {
        if (loadingOverlay != null) {
            loadingOverlay.setVisibility(loading ? View.VISIBLE : View.GONE);
        }
        if (btnSendQuestion != null) {
            btnSendQuestion.setEnabled(!loading);
        }
        if (btnQuestionBack != null) {
            btnQuestionBack.setEnabled(!loading);
        }
    }

    private void sendQuestion() {
        String date = etDate.getText().toString().trim();
        String title = etTitle.getText().toString().trim();
        String message = etMessage.getText().toString().trim();
        String sender = etSender.getText().toString().trim();

        if (date.isEmpty() || title.isEmpty() || message.isEmpty() || sender.isEmpty()) {
            Toast.makeText(this, "Fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        setLoading(true);
        Question question = new Question(date, title, message, sender);
        RetrofitClient.getApiService().sendQuestion(question).enqueue(new Callback<Question>() {
            @Override
            public void onResponse(Call<Question> call, Response<Question> response) {
                setLoading(false);
                if (response.code() == 201 || response.isSuccessful()) {
                    Toast.makeText(QuestionActivity.this,
                            "Question sent successfully", Toast.LENGTH_SHORT).show();
                    finish();
                } else if (response.code() == 400) {
                    Toast.makeText(QuestionActivity.this,
                            "Invalid data or empty fields", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(QuestionActivity.this,
                            "Server error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Question> call, Throwable t) {
                setLoading(false);
                Toast.makeText(QuestionActivity.this,
                        "No connection to the server: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}