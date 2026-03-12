package com.example.dejesusmobile;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        try {
            // GWA Calculator card
            android.view.View cardOne = findViewById(R.id.cardFeatureOne);
            if (cardOne != null) {
                cardOne.setOnClickListener(v ->
                        startActivity(new Intent(this, GwaActivity.class)));
            }

            // Sign Up card
            android.view.View cardTwo = findViewById(R.id.cardFeatureTwo);
            if (cardTwo != null) {
                cardTwo.setOnClickListener(v ->
                        startActivity(new Intent(this, SignUpActivity.class)));
            }

            // Settings card
            android.view.View cardThree = findViewById(R.id.cardFeatureThree);
            if (cardThree != null) {
                cardThree.setOnClickListener(v ->
                        startActivity(new Intent(this, SettingsActivity.class)));
            }
        } catch (Exception e) {
            android.util.Log.e("MainActivity", "Error in onCreate: " + e.getMessage());
        }
    }
}
