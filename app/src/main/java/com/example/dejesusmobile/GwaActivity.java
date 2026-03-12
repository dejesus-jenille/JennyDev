package com.example.dejesusmobile;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class GwaActivity extends AppCompatActivity {

    private EditText etPrelim, etMidterm, etPreFinal, etFinals, etResult;
    private TextView tvRemark;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gwa);

        try {
            // Initialize views
            etPrelim   = findViewById(R.id.etPrelim);
            etMidterm  = findViewById(R.id.etMidterm);
            etPreFinal = findViewById(R.id.etPreFinal);
            etFinals   = findViewById(R.id.etFinals);
            etResult   = findViewById(R.id.tvGradeResult);
            tvRemark   = findViewById(R.id.tvRemark);

            // Verify all views exist
            if (etPrelim == null || etMidterm == null || etPreFinal == null
                    || etFinals == null || etResult == null || tvRemark == null) {
                android.util.Log.e("GwaActivity", "One or more views not found!");
                return;
            }

            // Set click listeners
            findViewById(R.id.btnBack).setOnClickListener(v -> finish());
            findViewById(R.id.btnCompute).setOnClickListener(v -> compute());
        } catch (Exception e) {
            android.util.Log.e("GwaActivity", "Error in onCreate: " + e.getMessage());
        }
    }

    private void compute() {
        try {
            // Verify views are initialized
            if (etPrelim == null || etMidterm == null || etPreFinal == null
                    || etFinals == null || etResult == null || tvRemark == null) {
                android.util.Log.e("GwaActivity", "Views not properly initialized!");
                return;
            }

            String p  = etPrelim.getText().toString().trim();
            String m  = etMidterm.getText().toString().trim();
            String pf = etPreFinal.getText().toString().trim();
            String f  = etFinals.getText().toString().trim();

            // Check if all fields are filled
            if (TextUtils.isEmpty(p) || TextUtils.isEmpty(m)
                    || TextUtils.isEmpty(pf) || TextUtils.isEmpty(f)) {
                etResult.setText("");
                tvRemark.setText(R.string.fill_all_fields);
                return;
            }

            // Calculate GWA
            double gwa = Double.parseDouble(p)  * 0.20
                       + Double.parseDouble(m)  * 0.20
                       + Double.parseDouble(pf) * 0.20
                       + Double.parseDouble(f)  * 0.40;

            // Display result
            etResult.setText(String.format(Locale.US, "%.2f", gwa));
            tvRemark.setText(gwa >= 75 ? R.string.remark_passed : R.string.remark_failed);

        } catch (NumberFormatException e) {
            if (etResult != null && tvRemark != null) {
                etResult.setText("");
                tvRemark.setText(R.string.invalid_input);
            }
            android.util.Log.e("GwaActivity", "NumberFormatException: " + e.getMessage());
        } catch (Exception e) {
            android.util.Log.e("GwaActivity", "Error in compute: " + e.getMessage());
        }
    }
}



