package com.example.dejesusmobile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        try {
            toast("onCreate");
            View btnBack = findViewById(R.id.btnBack);
            if (btnBack != null) {
                btnBack.setOnClickListener(v -> finish());
            }
        } catch (Exception e) {
            android.util.Log.e("SettingsActivity", "Error in onCreate: " + e.getMessage());
        }
    }

    @Override
    protected void onStart()   { super.onStart();   toast("onStart");   }
    @Override protected void onResume()  { super.onResume();  toast("onResume");  }
    @Override protected void onPause()   { super.onPause();   toast("onPause");   }
    @Override protected void onStop()    { super.onStop();    toast("onStop");    }
    @Override protected void onRestart() { super.onRestart(); toast("onRestart"); }
    @Override protected void onDestroy() { super.onDestroy(); toast("onDestroy"); }

    private void toast(String event) {
        try {
            LayoutInflater inflater = getLayoutInflater();
            android.widget.FrameLayout parentView = new android.widget.FrameLayout(this);
            View layout = inflater.inflate(R.layout.toast_message, parentView, false);

            TextView tvMessage = layout.findViewById(R.id.tvToastMessage);
            if (tvMessage != null) {
                tvMessage.setText(String.format("%s!", event));
            }

            Toast toast = new Toast(getApplicationContext());
            toast.setDuration(Toast.LENGTH_SHORT);
            toast.setView(layout);
            toast.show();
        } catch (Exception e) {
            android.util.Log.e("SettingsActivity", "Error in toast: " + e.getMessage());
        }
    }
}
