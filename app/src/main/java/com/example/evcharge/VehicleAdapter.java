package com.example.evcharge;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class VehicleAdapter extends RecyclerView.Adapter<VehicleAdapter.ViewHolder> {

    Context context;
    ArrayList<Vehicle> list;
    int selectedPosition = -1;

    public VehicleAdapter(Context context, ArrayList<Vehicle> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_vehicle, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Vehicle vehicle = list.get(position);

        holder.txtName.setText(vehicle.getName());
        holder.imgVehicle.setImageResource(vehicle.getImage());

        // Highlight selected vehicle
        if (selectedPosition == position) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#E3F2FD"));
            holder.cardView.setCardElevation(12f);
        } else {
            holder.cardView.setCardBackgroundColor(Color.WHITE);
            holder.cardView.setCardElevation(6f);
        }

        holder.itemView.setOnClickListener(v -> {

            selectedPosition = position;
            notifyDataSetChanged();

            // Save selected vehicle
            SharedPreferences prefs =
                    context.getSharedPreferences("EV_APP", Context.MODE_PRIVATE);

            prefs.edit()
                    .putString("selectedVehicle", vehicle.getName())
                    .apply();

            // Move to GettingLocationActivity
            Intent intent = new Intent(context, GettingLocationActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgVehicle;
        TextView txtName;
        CardView cardView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgVehicle = itemView.findViewById(R.id.imgVehicle);
            txtName = itemView.findViewById(R.id.txtVehicleName);
            cardView = itemView.findViewById(R.id.cardVehicle);
        }
    }
}