package com.example.smarthub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** Screen 2: Login (ConstraintLayout). Links to Register and Forgot Password. */
public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail, tilPassword;
    private TextInputEditText etEmail, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tilEmail = findViewById(R.id.til_email);
        tilPassword = findViewById(R.id.til_password);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        Button btnLogin = findViewById(R.id.btn_login);
        Button btnRegister = findViewById(R.id.btn_register);
        TextView tvForgot = findViewById(R.id.tv_forgot);
        TextView tvDemo = findViewById(R.id.tv_demo);

        // Pre-fill email when coming back from Register / Reset Password
        String prefill = getIntent().getStringExtra(Constants.EXTRA_EMAIL);
        if (prefill != null) etEmail.setText(prefill);

        btnLogin.setOnClickListener(v -> attemptLogin());

        // Fills the hardcoded demo account so no typing mistakes (e.g. the @ key) can happen
        tvDemo.setOnClickListener(v -> {
            etEmail.setText("user@example.com");
            etPassword.setText("Pass@123");
            tilEmail.setError(null);
            tilPassword.setError(null);
        });

        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));

        tvForgot.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, ForgotPasswordActivity.class)));
    }

    private void attemptLogin() {
        tilEmail.setError(null);
        tilPassword.setError(null);

        String email = String.valueOf(etEmail.getText()).trim();
        String password = String.valueOf(etPassword.getText()).trim();

        boolean valid = true;
        if (Validator.isEmpty(email)) {
            tilEmail.setError(getString(R.string.error_email_required));
            valid = false;
        } else if (!Validator.isValidEmail(email)) {
            tilEmail.setError(getString(R.string.error_email_invalid));
            valid = false;
        }
        if (Validator.isEmpty(password)) {
            tilPassword.setError(getString(R.string.error_password_required));
            valid = false;
        }
        if (!valid) return;

        UserStore.User user = UserStore.authenticate(email, password);
        if (user == null) {
            // Visible inline error (stays on screen) + toast
            tilPassword.setError(getString(R.string.error_invalid_credentials));
            Toast.makeText(this, R.string.error_invalid_credentials, Toast.LENGTH_LONG).show();
            return;
        }

        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
        intent.putExtra(Constants.EXTRA_NAME, user.name);
        intent.putExtra(Constants.EXTRA_EMAIL, user.email);
        startActivity(intent);
        finish();
    }
}
