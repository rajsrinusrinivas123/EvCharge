package com.example.evcharge;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class StationListActivity extends AppCompatActivity
        implements StationAdapter.OnStationClickListener {

    RecyclerView recyclerView;
    StationAdapter adapter;
    ArrayList<ChargingStation> stationList;
    ArrayList<String> stationIds;

    DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_station_list);

        recyclerView = findViewById(R.id.recyclerViewStations);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        stationList = new ArrayList<>();
        stationIds = new ArrayList<>();

        adapter = new StationAdapter(this, stationList, this);
        recyclerView.setAdapter(adapter);

        dbRef = FirebaseDatabase.getInstance()
                .getReference("ChargingStations");

        loadStations();
    }

    private void loadStations() {

        dbRef.addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                stationList.clear();
                stationIds.clear();

                for (DataSnapshot data : snapshot.getChildren()) {

                    String id = data.getKey();

                    ChargingStation station =
                            data.getValue(ChargingStation.class);

                    if (station != null) {

                        stationList.add(station);
                        stationIds.add(id);
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

                Toast.makeText(StationListActivity.this,
                        "Failed to load stations",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    // 🔥 Station Click
    @Override
    public void onStationClick(int position) {

        ChargingStation station = stationList.get(position);
        String stationId = stationIds.get(position);

        Intent intent =
                new Intent(StationListActivity.this,
                        SlotBookingActivity.class);

        intent.putExtra("stationId", stationId);
        intent.putExtra("stationName", station.getName());
        intent.putExtra("stationLocation", station.getLocation());
        intent.putExtra("slots", station.getSlots());

        // ✅ NEW LINES ADDED
        intent.putExtra("chargerType", station.getChargerType());
        intent.putExtra("power", station.getPower());
        intent.putExtra("pricePerKwh", station.getPricePerKwh());
        intent.putExtra("vehicleType", station.getVehicleType());

        startActivity(intent);
    }
}