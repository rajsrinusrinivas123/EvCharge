package com.example.evcharge;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.Holder> {

    private final Context context;
    private final List<Booking> list;

    public BookingAdapter(Context context, List<Booking> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_booking, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {

        Booking booking = list.get(position);

        holder.txtStation.setText(booking.getStation());
        holder.txtDate.setText("📅 " + booking.getDate());
        holder.txtTime.setText("⏰ " + booking.getTime());

        holder.btnNavigate.setOnClickListener(v -> {

            String location = booking.getLocation();

            if (location == null || location.isEmpty()) {
                Toast.makeText(context,
                        "Location not available",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Open Google Maps navigation
            Uri gmmIntentUri = Uri.parse("google.navigation:q=" + Uri.encode(location));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");

            context.startActivity(mapIntent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class Holder extends RecyclerView.ViewHolder {

        TextView txtStation, txtDate, txtTime;
        Button btnNavigate;

        public Holder(@NonNull View itemView) {
            super(itemView);

            txtStation = itemView.findViewById(R.id.txtStation);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtTime = itemView.findViewById(R.id.txtTime);
            btnNavigate = itemView.findViewById(R.id.btnNavigate);
        }
    }
}