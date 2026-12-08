package com.example.smarthub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/** Screen 6: Dashboard (GridLayout of module cards), user info and Logout. */
public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // ----- user information -----
        String name = getIntent().getStringExtra(Constants.EXTRA_NAME);
        String email = getIntent().getStringExtra(Constants.EXTRA_EMAIL);

        TextView tvWelcome = findViewById(R.id.tv_welcome);
        TextView tvEmail = findViewById(R.id.tv_user_email);
        tvWelcome.setText(getString(R.string.welcome_user, name));
        tvEmail.setText(getString(R.string.label_email, email));

        // ----- module cards -----
        setupCard(R.id.card_courses, R.string.module_courses);
        setupCard(R.id.card_schedule, R.string.module_schedule);
        setupCard(R.id.card_notifications, R.string.module_notifications);
        setupCard(R.id.card_profile, R.string.module_profile);
        setupCard(R.id.card_settings, R.string.module_settings);
        setupCard(R.id.card_help, R.string.module_help);

        // ----- logout -----
        Button btnLogout = findViewById(R.id.btn_logout);
        btnLogout.setOnClickListener(v -> logout());
    }

    private void setupCard(int cardId, int titleRes) {
        View card = findViewById(cardId);
        card.setOnClickListener(v ->
                Toast.makeText(this, getString(R.string.msg_module_opened, getString(titleRes)),
                        Toast.LENGTH_SHORT).show());
    }

    /** Goes straight back to the Login screen. */
    private void logout() {
        Toast.makeText(this, R.string.msg_logged_out, Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}