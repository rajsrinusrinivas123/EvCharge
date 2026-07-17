package com.example.evcharge;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

public class GettingLocationActivity extends AppCompatActivity {

    private FusedLocationProviderClient fusedLocationClient;
    private static final int REQ_LOC = 101;

    TextView txtLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_getting_location);

        txtLocation = findViewById(R.id.txtLocation);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        getLocation();
    }

    private void getLocation() {

        if (ActivityCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQ_LOC
            );
            return;
        }

        fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {

            double lat = 12.9716;
            double lng = 77.5946;

            if (location != null) {
                lat = location.getLatitude();
                lng = location.getLongitude();
            }

            txtLocation.setText("Lat: " + lat + "\nLng: " + lng);

            final double finalLat = lat;
            final double finalLng = lng;

            // Move to next screen after 2 seconds
            new Handler().postDelayed(() -> {

                Intent intent = new Intent(
                        GettingLocationActivity.this,
                        MapsActivity.class
                );

                intent.putExtra("lat", finalLat);
                intent.putExtra("lng", finalLng);

                startActivity(intent);
                finish();

            }, 2000);
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQ_LOC
                && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

            getLocation();
        }
    }
}