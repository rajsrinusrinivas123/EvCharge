package com.example.evcharge;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MapsActivity extends AppCompatActivity {

    String[] stationNames = {
            "MG Road EV Station",
            "Indiranagar Charging",
            "Whitefield EV Hub",
            "Electronic City Charge Point",
            "Koramangala EV Zone",
            "Jayanagar Fast Charge",
            "Hebbal EV Connect",
            "Yelahanka Green Charge",
            "Marathahalli Power Hub",
            "Banashankari EV Point"
    };

    String[] locations = {
            "MG Road, Bangalore",
            "Indiranagar, Bangalore",
            "Whitefield, Bangalore",
            "Electronic City, Bangalore",
            "Koramangala, Bangalore",
            "Jayanagar, Bangalore",
            "Hebbal, Bangalore",
            "Yelahanka, Bangalore",
            "Marathahalli, Bangalore",
            "Banashankari, Bangalore"
    };

    String[] chargerTypes = {
            "Type2", "Type2", "CCS2", "DC Fast", "Type2",
            "CCS2", "Type2", "DC Fast", "CCS2", "Type2"
    };

    String[] powers = {
            "22kW", "22kW", "120kW", "60kW", "30kW",
            "90kW", "40kW", "75kW", "100kW", "25kW"
    };

    int[] slots = {6, 4, 8, 5, 7, 3, 6, 4, 9, 5};

    double[] prices = {18.0, 19.5, 21.99, 20.0, 18.5, 22.0, 19.0, 23.5, 24.0, 17.5};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        LinearLayout stationContainer = findViewById(R.id.stationContainer);

        for (int i = 0; i < stationNames.length; i++) {
            View stationView = getLayoutInflater().inflate(R.layout.station_item, stationContainer, false);

            TextView name = stationView.findViewById(R.id.stationName);
            TextView location = stationView.findViewById(R.id.stationLocation);
            TextView details = stationView.findViewById(R.id.stationDetails);
            CardView card = stationView.findViewById(R.id.stationCard);

            name.setText(stationNames[i]);
            location.setText(locations[i]);
            details.setText(chargerTypes[i] + " • " + powers[i] + " • Available Slots: " + slots[i]);

            int finalI = i;
            card.setOnClickListener(v -> openBooking(finalI));

            stationContainer.addView(stationView);
        }
    }

    private void openBooking(int index) {
        Intent intent = new Intent(MapsActivity.this, SlotBookingActivity.class);

        intent.putExtra("stationId", "station" + (index + 1));
        intent.putExtra("stationName", stationNames[index]);
        intent.putExtra("stationLocation", locations[index]);
        intent.putExtra("slots", slots[index]);
        intent.putExtra("chargerType", chargerTypes[index]);
        intent.putExtra("power", powers[index]);
        intent.putExtra("vehicleType", "Car");
        intent.putExtra("pricePerKwh", prices[index]);

        startActivity(intent);
    }
}
