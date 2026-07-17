package com.example.evcharge;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboardActivity extends AppCompatActivity {

    TextView txtStations, txtBookings, txtRevenue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        txtStations = findViewById(R.id.txtStations);
        txtBookings = findViewById(R.id.txtBookings);
        txtRevenue = findViewById(R.id.txtRevenue);

        txtStations.setText("3");
        txtBookings.setText("5");
        txtRevenue.setText("₹1000");
    }
}