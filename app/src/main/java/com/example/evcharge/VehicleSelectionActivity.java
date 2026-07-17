package com.example.evcharge;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

public class VehicleSelectionActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Vehicle> vehicleList;
    ArrayList<Vehicle> filteredList;
    VehicleAdapter adapter;

    EditText edtSearchVehicle;
    TabLayout tabVehicleBrand;
    Button btnAddVehicle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vehicle_selection);

        recyclerView = findViewById(R.id.recyclerViewVehicles);
        edtSearchVehicle = findViewById(R.id.edtSearchVehicle);
        tabVehicleBrand = findViewById(R.id.tabVehicleBrand);
        btnAddVehicle = findViewById(R.id.btnAddVehicle);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        vehicleList = new ArrayList<>();
        filteredList = new ArrayList<>();

        // Vehicles
        vehicleList.add(new Vehicle("Tata Nexon EV", R.drawable.tata_nexon));
        vehicleList.add(new Vehicle("Hyundai Creta EV", R.drawable.hyunda_creta));
        vehicleList.add(new Vehicle("Mahendra BE6", R.drawable.mahendra_be6));
        vehicleList.add(new Vehicle("Maruthi E Vitara", R.drawable.maruthi_e_vitara));

        filteredList.addAll(vehicleList);

        adapter = new VehicleAdapter(this, filteredList);
        recyclerView.setAdapter(adapter);

        // Tabs
        tabVehicleBrand.addTab(tabVehicleBrand.newTab().setText("All"));
        tabVehicleBrand.addTab(tabVehicleBrand.newTab().setText("Tata"));
        tabVehicleBrand.addTab(tabVehicleBrand.newTab().setText("Hyundai"));
        tabVehicleBrand.addTab(tabVehicleBrand.newTab().setText("Mahendra"));
        tabVehicleBrand.addTab(tabVehicleBrand.newTab().setText("Maruthi"));

        tabVehicleBrand.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {

            @Override
            public void onTabSelected(TabLayout.Tab tab) {

                String brand = tab.getText().toString();

                filteredList.clear();

                if (brand.equals("All")) {
                    filteredList.addAll(vehicleList);
                } else {

                    for (Vehicle v : vehicleList) {
                        if (v.getName().contains(brand)) {
                            filteredList.add(v);
                        }
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Search
        edtSearchVehicle.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String query = s.toString().toLowerCase();

                filteredList.clear();

                for (Vehicle v : vehicleList) {
                    if (v.getName().toLowerCase().contains(query)) {
                        filteredList.add(v);
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Add Vehicle Button
        btnAddVehicle.setOnClickListener(v -> {

            vehicleList.add(new Vehicle("MG ZS EV", R.drawable.tata_nexon));
            filteredList.clear();
            filteredList.addAll(vehicleList);

            adapter.notifyDataSetChanged();
        });
    }
}