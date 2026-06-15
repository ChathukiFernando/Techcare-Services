package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TipAdapter extends RecyclerView.Adapter<TipAdapter.TipViewHolder> {

    private final List<Tip> tips;

    public TipAdapter(List<Tip> tips) {
        this.tips = tips;
    }

    @NonNull
    @Override
    public TipViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_tip, parent, false);
        return new TipViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TipViewHolder holder, int position) {
        Tip tip = tips.get(position);
        holder.txtTipTitle.setText(tip.getTitle());
        holder.txtTipDescription.setText(tip.getDescription());

        boolean isExpanded = tip.isExpanded();
        holder.expandableLayout.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
        holder.imgArrow.setRotation(isExpanded ? 180 : 0);

        holder.titleLayout.setOnClickListener(v -> {
            tip.setExpanded(!isExpanded);
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return tips.size();
    }

    static class TipViewHolder extends RecyclerView.ViewHolder {
        TextView txtTipTitle;
        TextView txtTipDescription;
        LinearLayout expandableLayout;
        RelativeLayout titleLayout;
        ImageView imgArrow;

        public TipViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTipTitle = itemView.findViewById(R.id.txtTipTitle);
            txtTipDescription = itemView.findViewById(R.id.txtTipDescription);
            expandableLayout = itemView.findViewById(R.id.expandableLayout);
            titleLayout = itemView.findViewById(R.id.titleLayout);
            imgArrow = itemView.findViewById(R.id.imgArrow);
        }
    }
}
