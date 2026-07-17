package com.example.evcharge;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class SlotBookingActivity extends AppCompatActivity {

    TextView txtStationName, txtStationLocation, txtAvailableSlots;
    TextView txtDate, txtTime;
    TextView txtChargerType, txtPower, txtVehicleType;

    RecyclerView recyclerConnectors;

    Button btnBookSlot;

    ConnectorAdapter adapter;

    String stationName, stationLocation, stationId;
    String chargerType, power, vehicleType;

    int availableSlots;

    DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_slot_booking);

        txtStationName = findViewById(R.id.txtStationName);
        txtStationLocation = findViewById(R.id.txtStationLocation);
        txtAvailableSlots = findViewById(R.id.txtAvailableSlots);
        txtDate = findViewById(R.id.txtDate);
        txtTime = findViewById(R.id.txtTime);
        txtChargerType = findViewById(R.id.txtChargerType);
        txtVehicleType = findViewById(R.id.txtVehicleType);
        txtPower = findViewById(R.id.txtPower);
        btnBookSlot = findViewById(R.id.btnBookSlot);

        recyclerConnectors = findViewById(R.id.recyclerConnectors);

        dbRef = FirebaseDatabase.getInstance()
                .getReference("ChargingStations");

        // Receive data from MapsActivity
        stationName = getIntent().getStringExtra("stationName");
        stationLocation = getIntent().getStringExtra("stationLocation");
        stationId = getIntent().getStringExtra("stationId");
        availableSlots = getIntent().getIntExtra("slots", 0);

        chargerType = getIntent().getStringExtra("chargerType");
        power = getIntent().getStringExtra("power");
        vehicleType = getIntent().getStringExtra("vehicleType");

        txtStationName.setText(stationName);
        txtStationLocation.setText(stationLocation);
        txtAvailableSlots.setText("Available Slots: " + availableSlots);

        txtChargerType.setText("Charger Type: " + chargerType);
        txtPower.setText("Power: " + power);
        txtVehicleType.setText("Vehicle Type: " + vehicleType);

        // Restrict to Cars Only
        if (vehicleType != null && !vehicleType.equalsIgnoreCase("Car")) {

            Toast.makeText(this,
                    "This station supports Cars only 🚗",
                    Toast.LENGTH_LONG).show();

            finish();
        }

        // RecyclerView setup
        recyclerConnectors.setLayoutManager(new LinearLayoutManager(this));

        List<Connector> connectors = new ArrayList<>();

        connectors.add(new Connector("CCS2", "180kW", "Available"));
        connectors.add(new Connector("Type2", "22kW", "Busy"));
        connectors.add(new Connector("CCS2", "120kW", "Available"));

        adapter = new ConnectorAdapter(connectors);
        recyclerConnectors.setAdapter(adapter);

        // UPDATE CHARGER TYPE WHEN CONNECTOR SELECTED
        adapter.setOnConnectorSelectedListener(connector -> {

            txtChargerType.setText("Charger Type: " + connector.getType());
            txtPower.setText("Power: " + connector.getPower());

        });

        txtDate.setOnClickListener(v -> showDatePicker());
        txtTime.setOnClickListener(v -> showTimePicker());

        btnBookSlot.setOnClickListener(v -> bookSlot());
    }

    private void bookSlot() {

        if (stationId == null) {

            Toast.makeText(this,
                    "Station ID missing!",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (availableSlots <= 0) {

            Toast.makeText(this,
                    "No slots available ❌",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Connector selectedConnector = adapter.getSelectedConnector();

        if (selectedConnector == null) {

            Toast.makeText(this,
                    "Please select a connector",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String date = txtDate.getText().toString().trim();
        String time = txtTime.getText().toString().trim();

        if (date.isEmpty() || time.isEmpty()) {

            Toast.makeText(this,
                    "Select date & time",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, BookingSummaryActivity.class);

        intent.putExtra("stationId", stationId);
        intent.putExtra("stationName", stationName);
        intent.putExtra("stationLocation", stationLocation);
        intent.putExtra("connectorType", selectedConnector.getType());
        intent.putExtra("power", selectedConnector.getPower());
        intent.putExtra("date", date);
        intent.putExtra("time", time);
        intent.putExtra("slots", availableSlots);

        startActivity(intent);
    }

    private void showDatePicker() {

        Calendar cal = Calendar.getInstance();

        new DatePickerDialog(this,
                (view, year, month, day) ->
                        txtDate.setText(day + "/" + (month + 1) + "/" + year),
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    private void showTimePicker() {

        Calendar cal = Calendar.getInstance();

        new TimePickerDialog(this,
                (view, hour, minute) ->
                        txtTime.setText(hour + ":" + String.format("%02d", minute)),
                cal.get(Calendar.HOUR_OF_DAY),
                cal.get(Calendar.MINUTE),
                true
        ).show();
    }
}