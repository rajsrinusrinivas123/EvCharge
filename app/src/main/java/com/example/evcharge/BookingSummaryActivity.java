package com.example.evcharge;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BookingSummaryActivity extends AppCompatActivity {

    TextView txtStation, txtLocation, txtDate, txtTime, txtPrice;
    Button btnPay;

    String stationName, stationLocation, date, time;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_summary);

        txtStation = findViewById(R.id.txtStation);
        txtLocation = findViewById(R.id.txtLocation);
        txtDate = findViewById(R.id.txtDate);
        txtTime = findViewById(R.id.txtTime);
        txtPrice = findViewById(R.id.txtPrice);

        btnPay = findViewById(R.id.btnPay);

        // Receive data from SlotBookingActivity
        stationName = getIntent().getStringExtra("stationName");
        stationLocation = getIntent().getStringExtra("stationLocation");
        date = getIntent().getStringExtra("date");
        time = getIntent().getStringExtra("time");

        txtStation.setText(stationName);
        txtLocation.setText(stationLocation);
        txtDate.setText(date);
        txtTime.setText(time);
        txtPrice.setText("₹18 / kWh");

        btnPay.setOnClickListener(v -> {

            Intent intent = new Intent(
                    BookingSummaryActivity.this,
                    PaymentActivity.class);

            intent.putExtra("stationName", stationName);
            intent.putExtra("stationLocation", stationLocation);
            intent.putExtra("date", date);
            intent.putExtra("time", time);

            startActivity(intent);

            finish(); // prevents returning to this page
        });
    }
}