package com.example.smarthub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** Screen 5: new password + confirm password with validation. */
public class ResetPasswordActivity extends AppCompatActivity {

    private TextInputLayout tilPassword, tilConfirm;
    private TextInputEditText etPassword, etConfirm;
    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        email = getIntent().getStringExtra(Constants.EXTRA_EMAIL);

        tilPassword = findViewById(R.id.til_password);
        tilConfirm = findViewById(R.id.til_confirm);
        etPassword = findViewById(R.id.et_password);
        etConfirm = findViewById(R.id.et_confirm);
        TextView tvEmail = findViewById(R.id.tv_reset_email);
        Button btnReset = findViewById(R.id.btn_reset);

        tvEmail.setText(email);
        btnReset.setOnClickListener(v -> resetPassword());
    }

    private void resetPassword() {
        tilPassword.setError(null);
        tilConfirm.setError(null);

        String password = String.valueOf(etPassword.getText()).trim();
        String confirm = String.valueOf(etConfirm.getText()).trim();

        boolean valid = true;
        if (Validator.isEmpty(password)) {
            tilPassword.setError(getString(R.string.error_password_required));
            valid = false;
        } else if (!Validator.isValidPassword(password)) {
            tilPassword.setError(getString(R.string.error_password_short, Validator.MIN_PASSWORD_LENGTH));
            valid = false;
        }
        if (Validator.isEmpty(confirm)) {
            tilConfirm.setError(getString(R.string.error_confirm_required));
            valid = false;
        } else if (!confirm.equals(password)) {
            tilConfirm.setError(getString(R.string.error_confirm_mismatch));
            valid = false;
        }
        if (!valid) return;

        UserStore.updatePassword(email, password);
        Toast.makeText(this, R.string.msg_reset_success, Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(ResetPasswordActivity.this, LoginActivity.class);
        intent.putExtra(Constants.EXTRA_EMAIL, email);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
