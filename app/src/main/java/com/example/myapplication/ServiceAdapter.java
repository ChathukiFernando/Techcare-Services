package com.example.myapplication;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder> {

    private final String[] services;
    private final Set<String> selectedServices = new HashSet<>();

    public ServiceAdapter(String[] services) {
        this.services = services;
    }

    @NonNull
    @Override
    public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_service, parent, false);
        return new ServiceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
        String service = services[position];
        holder.txtServiceName.setText(service);

        // Update UI based on selection state
        if (selectedServices.contains(service)) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#8FCCE8")); // Lighter blue for selected
            holder.chkSelectService.setChecked(true);
        } else {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#6098C5")); // Default blue
            holder.chkSelectService.setChecked(false);
        }

        holder.itemView.setOnClickListener(v -> {
            if (selectedServices.contains(service)) {
                selectedServices.remove(service);
            } else {
                selectedServices.add(service);
            }
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return services.length;
    }

    public ArrayList<String> getSelectedServices() {
        return new ArrayList<>(selectedServices);
    }

    static class ServiceViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView txtServiceName;
        CheckBox chkSelectService;

        public ServiceViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = (CardView) itemView;
            txtServiceName = itemView.findViewById(R.id.txtServiceName);
            chkSelectService = itemView.findViewById(R.id.chkSelectService);
        }
    }
}
