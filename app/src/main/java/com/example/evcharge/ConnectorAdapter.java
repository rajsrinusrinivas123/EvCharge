package com.example.evcharge;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ConnectorAdapter extends RecyclerView.Adapter<ConnectorAdapter.ViewHolder> {

    List<Connector> list;
    int selectedPosition = -1;

    // Listener
    public interface OnConnectorSelectedListener{
        void onConnectorSelected(Connector connector);
    }

    OnConnectorSelectedListener listener;

    public void setOnConnectorSelectedListener(OnConnectorSelectedListener listener){
        this.listener = listener;
    }

    public ConnectorAdapter(List<Connector> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_connector, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Connector connector = list.get(position);

        holder.txtType.setText(connector.getType());
        holder.txtPower.setText("Power: " + connector.getPower());
        holder.txtStatus.setText(connector.getStatus());

        // Highlight selected connector
        if (selectedPosition == position) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#C8E6C9"));
        } else {
            holder.cardView.setCardBackgroundColor(Color.WHITE);
        }

        holder.itemView.setOnClickListener(v -> {

            if(connector.getStatus().equalsIgnoreCase("Busy")){
                return;
            }

            selectedPosition = position;

            // Send selected connector to activity
            if(listener != null){
                listener.onConnectorSelected(connector);
            }

            notifyDataSetChanged();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public Connector getSelectedConnector(){
        if(selectedPosition != -1){
            return list.get(selectedPosition);
        }
        return null;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtType, txtPower, txtStatus;
        CardView cardView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtType = itemView.findViewById(R.id.txtConnectorType);
            txtPower = itemView.findViewById(R.id.txtConnectorPower);
            txtStatus = itemView.findViewById(R.id.txtConnectorStatus);
            cardView = itemView.findViewById(R.id.cardConnector);
        }
    }
}