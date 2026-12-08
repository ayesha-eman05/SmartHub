package com.example.smarthub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** Screen 4: accepts an email and starts a SIMULATED password recovery. */
public class ForgotPasswordActivity extends AppCompatActivity {

    private TextInputLayout tilEmail;
    private TextInputEditText etEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        tilEmail = findViewById(R.id.til_email);
        etEmail = findViewById(R.id.et_email);
        Button btnSend = findViewById(R.id.btn_send_reset);
        TextView tvBack = findViewById(R.id.tv_back_login);

        btnSend.setOnClickListener(v -> sendRecovery());
        tvBack.setOnClickListener(v -> finish());
    }

    private void sendRecovery() {
        tilEmail.setError(null);
        String email = String.valueOf(etEmail.getText()).trim();

        if (Validator.isEmpty(email)) {
            tilEmail.setError(getString(R.string.error_email_required));
            return;
        }
        if (!Validator.isValidEmail(email)) {
            tilEmail.setError(getString(R.string.error_email_invalid));
            return;
        }

        // Simulated recovery: no real email is sent and any valid email is accepted
        Toast.makeText(this, getString(R.string.msg_recovery_sent, email), Toast.LENGTH_LONG).show();

        Intent intent = new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class);
        intent.putExtra(Constants.EXTRA_EMAIL, email.toLowerCase());
        startActivity(intent);
        finish();
    }
}