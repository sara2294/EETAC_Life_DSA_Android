package edu.upc.dsa.eetaclife;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import edu.upc.dsa.eetaclife.api.RetrofitClient;
import edu.upc.dsa.eetaclife.models.AuthResponse;
import edu.upc.dsa.eetaclife.models.Credentials;
import edu.upc.dsa.eetaclife.session.SessionStore;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin, btnGoToRegister, btnForgotPassword;
    private View loadingOverlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etLoginUsername);
        etPassword = findViewById(R.id.etLoginPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnGoToRegister = findViewById(R.id.btnGoToRegister);
        btnForgotPassword = findViewById(R.id.btnForgotPassword);
        loadingOverlay = findViewById(R.id.loadingOverlay);

        btnLogin.setOnClickListener(v -> loginUser());
        btnGoToRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
        btnForgotPassword.setOnClickListener(v ->
                Toast.makeText(this, "Contact support / Coming soon", Toast.LENGTH_SHORT).show());
    }

    private void setLoading(boolean loading) {
        if (loadingOverlay != null) {
            loadingOverlay.setVisibility(loading ? View.VISIBLE : View.GONE);
        }
        if (btnLogin != null) {
            btnLogin.setEnabled(!loading);
        }
        if (btnGoToRegister != null) {
            btnGoToRegister.setEnabled(!loading);
        }
        if (btnForgotPassword != null) {
            btnForgotPassword.setEnabled(!loading);
        }
    }

    private void loginUser() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Fill in username and password", Toast.LENGTH_SHORT).show();
            return;
        }

        setLoading(true);
        Credentials credentials = new Credentials(username, password);
        RetrofitClient.getApiService().loginUser(credentials).enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                setLoading(false);
                if (response.isSuccessful() && response.body() != null) {
                    AuthResponse auth = response.body();

                    if (auth.getToken() == null || auth.getToken().isEmpty()
                            || auth.getUser() == null
                            || auth.getUser().getIdUser() == null
                            || auth.getUser().getIdUser().isEmpty()) {

                        Toast.makeText(LoginActivity.this,
                                "Invalid server response", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    SessionStore.saveToken(LoginActivity.this, auth.getToken());
                    SessionStore.saveUserId(LoginActivity.this, auth.getUser().getIdUser());
                    Toast.makeText(LoginActivity.this,
                            "Welcome, " + username + "!", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(LoginActivity.this, InicioActivity.class));
                    finish();
                } else if (response.code() == 401 || response.code() == 404) {
                    Toast.makeText(LoginActivity.this,
                            "Invalid username or password", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(LoginActivity.this,
                            "Server error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable error) {
                setLoading(false);
                Toast.makeText(LoginActivity.this,
                        "No connection to the server: " + error.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}