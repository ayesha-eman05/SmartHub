package com.example.smarthub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** Screen 3: Register (LinearLayout) with name, email, password, confirm password validation. */
public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout tilName, tilEmail, tilPassword, tilConfirm;
    private TextInputEditText etName, etEmail, etPassword, etConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        tilName = findViewById(R.id.til_name);
        tilEmail = findViewById(R.id.til_email);
        tilPassword = findViewById(R.id.til_password);
        tilConfirm = findViewById(R.id.til_confirm);
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        etConfirm = findViewById(R.id.et_confirm);
        Button btnCreate = findViewById(R.id.btn_create_account);
        TextView tvBack = findViewById(R.id.tv_back_login);

        btnCreate.setOnClickListener(v -> attemptRegister());
        tvBack.setOnClickListener(v -> finish()); // back to Login
    }

    private void attemptRegister() {
        tilName.setError(null);
        tilEmail.setError(null);
        tilPassword.setError(null);
        tilConfirm.setError(null);

        String name = String.valueOf(etName.getText()).trim();
        String email = String.valueOf(etEmail.getText()).trim();
        String password = String.valueOf(etPassword.getText()).trim();
        String confirm = String.valueOf(etConfirm.getText()).trim();

        boolean valid = true;

        if (Validator.isEmpty(name)) {
            tilName.setError(getString(R.string.error_name_required));
            valid = false;
        }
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

        if (!UserStore.register(name, email, password)) {
            tilEmail.setError(getString(R.string.error_email_exists));
            return;
        }

        Toast.makeText(this, R.string.msg_register_success, Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
        intent.putExtra(Constants.EXTRA_EMAIL, email.toLowerCase());
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
