package com.example.evcharge;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StationAdapter
        extends RecyclerView.Adapter<StationAdapter.ViewHolder> {

    Context context;
    ArrayList<ChargingStation> list;
    OnStationClickListener listener;

    // Interface for click
    public interface OnStationClickListener {
        void onStationClick(int position);
    }

    public StationAdapter(Context context,
                          ArrayList<ChargingStation> list,
                          OnStationClickListener listener) {

        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                         int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_station, parent, false);

        return new ViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,
                                 int position) {

        ChargingStation station = list.get(position);

        holder.txtName.setText(station.getName());
        holder.txtLocation.setText(station.getLocation());
        holder.txtSlots.setText("Slots: " + station.getSlots());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtName, txtLocation, txtSlots;

        public ViewHolder(@NonNull View itemView,
                          OnStationClickListener listener) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtStationName);
            txtLocation = itemView.findViewById(R.id.txtLocation);
            txtSlots = itemView.findViewById(R.id.txtSlots);

            itemView.setOnClickListener(v -> {

                if (listener != null &&
                        getAdapterPosition() != RecyclerView.NO_POSITION) {

                    listener.onStationClick(getAdapterPosition());
                }
            });
        }
    }
}
