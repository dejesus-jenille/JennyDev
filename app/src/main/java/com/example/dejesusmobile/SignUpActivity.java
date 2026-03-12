package com.example.dejesusmobile;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    private EditText etFirstName, etLastName, etEmail, etPassword, etConfirm;
    private boolean showPw = false, showConfirm = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        try {
            etFirstName = findViewById(R.id.etFirstName);
            etLastName  = findViewById(R.id.etLastName);
            etEmail     = findViewById(R.id.etEmail);
            etPassword  = findViewById(R.id.etPassword);
            etConfirm   = findViewById(R.id.etConfirmPassword);

            android.view.View btnBack = findViewById(R.id.btnBack);
            if (btnBack != null) {
                btnBack.setOnClickListener(v -> finish());
            }

            android.view.View togglePw = findViewById(R.id.btnTogglePw);
            if (togglePw != null) {
                togglePw.setOnClickListener(v -> {
                    if (etPassword != null) {
                        showPw = !showPw;
                        toggleVisibility(etPassword, showPw);
                    }
                });
            }

            android.view.View toggleConfirm = findViewById(R.id.btnToggleConfirmPw);
            if (toggleConfirm != null) {
                toggleConfirm.setOnClickListener(v -> {
                    if (etConfirm != null) {
                        showConfirm = !showConfirm;
                        toggleVisibility(etConfirm, showConfirm);
                    }
                });
            }

            android.view.View btnCreate = findViewById(R.id.btnCreateAccount);
            if (btnCreate != null) {
                btnCreate.setOnClickListener(v -> attemptSignUp());
            }
        } catch (Exception e) {
            android.util.Log.e("SignUpActivity", "Error in onCreate: " + e.getMessage());
        }
    }

    private void toggleVisibility(EditText field, boolean visible) {
        field.setInputType(visible
                ? InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                : InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        field.setSelection(field.length());
    }

    private void attemptSignUp() {
        String first    = etFirstName.getText().toString().trim();
        String last     = etLastName.getText().toString().trim();
        String email    = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();
        String confirm  = etConfirm.getText().toString();

        if (TextUtils.isEmpty(first) || TextUtils.isEmpty(last)) {
            toast("Please enter your full name."); return;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            toast("Please enter a valid email."); return;
        }
        if (password.length() < 8) {
            toast("Password must be at least 8 characters."); return;
        }
        if (!password.equals(confirm)) {
            toast("Passwords do not match."); return;
        }

        Intent intent = new Intent(this, WelcomeActivity.class);
        intent.putExtra("fullName", first + " " + last);
        startActivity(intent);
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
