package com.example.dejesusmobile;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        try {
            String fullName = getIntent().getStringExtra("fullName");
            android.widget.TextView tvWelcome = findViewById(R.id.tvWelcomeMessage);
            if (tvWelcome != null) {
                if (fullName != null && !fullName.isEmpty()) {
                    tvWelcome.setText(String.format(getResources().getString(R.string.welcome_title_with_name), fullName));
                } else {
                    tvWelcome.setText(R.string.welcome_title);
                }
            }

            android.view.View btnBack = findViewById(R.id.btnBack);
            if (btnBack != null) {
                btnBack.setOnClickListener(v -> finish());
            }

            android.view.View btnGoHome = findViewById(R.id.btnGoHome);
            if (btnGoHome != null) {
                btnGoHome.setOnClickListener(v -> {
                    startActivity(new Intent(this, MainActivity.class)
                            .setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP));
                    finish();
                });
            }
        } catch (Exception e) {
            android.util.Log.e("WelcomeActivity", "Error in onCreate: " + e.getMessage());
        }
    }
}

