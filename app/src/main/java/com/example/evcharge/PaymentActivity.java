package com.example.evcharge;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends AppCompatActivity {

    EditText edtCardNumber, edtExpiry, edtCvv;
    Button btnSaveCard, btnPay;
    TextView txtAutoPay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        edtCardNumber = findViewById(R.id.edtCardNumber);
        edtExpiry = findViewById(R.id.edtExpiry);
        edtCvv = findViewById(R.id.edtCvv);

        btnSaveCard = findViewById(R.id.btnSaveCard);
        btnPay = findViewById(R.id.btnPay);

        txtAutoPay = findViewById(R.id.txtAutoPay);

        // Save card
        btnSaveCard.setOnClickListener(v -> {

            String card = edtCardNumber.getText().toString().trim();
            String expiry = edtExpiry.getText().toString().trim();
            String cvv = edtCvv.getText().toString().trim();

            if(card.isEmpty() || expiry.isEmpty() || cvv.isEmpty()){

                Toast.makeText(this,
                        "Please enter card details",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            txtAutoPay.setText("✅ AutoPay Enabled");

            Toast.makeText(this,
                    "Card Saved Successfully",
                    Toast.LENGTH_SHORT).show();
        });

        // Confirm payment
        btnPay.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Card Added Successfully",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(
                    PaymentActivity.this,
                    MyBookingsActivity.class);

            // Clear all previous activities (BookingSummary, SlotBooking etc.)
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
        });
    }
}