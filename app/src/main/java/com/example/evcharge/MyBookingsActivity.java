package com.example.evcharge;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MyBookingsActivity extends AppCompatActivity {

    Button btnStartCharging, btnConnect;
    TextView txtConnectorStatus;

    boolean connectorConnected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        btnStartCharging = findViewById(R.id.btnStartCharging);
        btnConnect = findViewById(R.id.btnConnect);
        txtConnectorStatus = findViewById(R.id.txtConnectorStatus);

        // Connect charger
        btnConnect.setOnClickListener(v -> {

            connectorConnected = true;

            txtConnectorStatus.setText("Connector Status: Connected ✅");
            txtConnectorStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));

            btnStartCharging.setEnabled(true);
        });

        // Start charging
        btnStartCharging.setOnClickListener(v -> {

            if(connectorConnected){

                Intent intent = new Intent(
                        MyBookingsActivity.this,
                        ChargingSessionActivity.class);

                startActivity(intent);
            }
        });
    }
}