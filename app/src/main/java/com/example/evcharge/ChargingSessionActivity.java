package com.example.evcharge;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ChargingSessionActivity extends AppCompatActivity {

    TextView txtEnergy, txtAmount;
    ProgressBar progressCharging;
    Button btnStartCharging, btnStopCharging;

    double energy = 0;
    double pricePerKwh = 18;

    boolean charging = false;

    Handler handler = new Handler();

    Runnable runnable = new Runnable() {
        @Override
        public void run() {

            if (charging) {

                energy += 0.5;

                txtEnergy.setText("Energy Used: " + energy + " kWh");

                progressCharging.setProgress((int) energy);

                handler.postDelayed(this, 1000);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_charging_session);

        txtEnergy = findViewById(R.id.txtEnergy);
        txtAmount = findViewById(R.id.txtAmount);
        progressCharging = findViewById(R.id.progressCharging);

        btnStartCharging = findViewById(R.id.btnStartCharging);
        btnStopCharging = findViewById(R.id.btnStopCharging);

        progressCharging.setMax(100);

        btnStartCharging.setOnClickListener(v -> startCharging());
        btnStopCharging.setOnClickListener(v -> stopCharging());
    }

    private void startCharging() {

        charging = true;

        Toast.makeText(this,
                "Charging Started ⚡",
                Toast.LENGTH_SHORT).show();

        handler.post(runnable);
    }

    private void stopCharging() {

        charging = false;

        handler.removeCallbacks(runnable);

        double total = energy * pricePerKwh;

        txtAmount.setText("Total Amount: ₹" + total);

        Toast.makeText(this,
                "Charging Completed\nAutoPay Deducted ₹" + total,
                Toast.LENGTH_LONG).show();

        // Move to Maps screen after charging
        new Handler().postDelayed(() -> {

            Intent intent = new Intent(
                    ChargingSessionActivity.this,
                    MapsActivity.class);

            // clear previous screens
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);

            finish();

        }, 2000);
    }
}