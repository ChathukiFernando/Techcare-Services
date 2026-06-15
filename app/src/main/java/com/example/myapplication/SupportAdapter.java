package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SupportAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_MAIN_HEADER = 0;
    private static final int TYPE_CONTACT = 1;
    private static final int TYPE_HEADER = 2;
    private static final int TYPE_TIP = 3;

    private final List<Object> items;
    private final Context context;

    public SupportAdapter(Context context, List<Object> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getItemViewType(int position) {
        Object item = items.get(position);
        if (item instanceof String) {
            String s = (String) item;
            if (s.equals("MAIN_HEADER")) return TYPE_MAIN_HEADER;
            if (s.equals("CONTACT_SECTION")) return TYPE_CONTACT;
            return TYPE_HEADER;
        } else if (item instanceof Tip) {
            return TYPE_TIP;
        }
        return -1;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        switch (viewType) {
            case TYPE_MAIN_HEADER:
                return new MainHeaderViewHolder(inflater.inflate(R.layout.list_item_main_header, parent, false));
            case TYPE_CONTACT:
                return new ContactViewHolder(inflater.inflate(R.layout.list_item_contact, parent, false));
            case TYPE_HEADER:
                return new HeaderViewHolder(inflater.inflate(R.layout.list_item_header, parent, false));
            case TYPE_TIP:
                return new TipViewHolder(inflater.inflate(R.layout.list_item_tip, parent, false));
            default:
                throw new IllegalArgumentException("Invalid view type");
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int viewType = getItemViewType(position);
        switch (viewType) {
            case TYPE_HEADER:
                ((HeaderViewHolder) holder).bind((String) items.get(position));
                break;
            case TYPE_TIP:
                ((TipViewHolder) holder).bind((Tip) items.get(position));
                break;
            // Main header and Contact have no data to bind, they are static
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    // --- ViewHolders ---

    class MainHeaderViewHolder extends RecyclerView.ViewHolder {
        public MainHeaderViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }

    class ContactViewHolder extends RecyclerView.ViewHolder {
        Button btnCall, btnEmail;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            btnCall = itemView.findViewById(R.id.btnCall);
            btnEmail = itemView.findViewById(R.id.btnEmail);

            btnCall.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:1234567890"));
                context.startActivity(intent);
            });

            btnEmail.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setData(Uri.parse("mailto:support@techcare.com"));
                context.startActivity(intent);
            });
        }
    }

    class HeaderViewHolder extends RecyclerView.ViewHolder {
        TextView headerText;

        public HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
            headerText = (TextView) itemView;
        }

        void bind(String text) {
            headerText.setText(text);
        }
    }

    class TipViewHolder extends RecyclerView.ViewHolder {
        TextView txtTipTitle, txtTipDescription;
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

        void bind(final Tip tip) {
            txtTipTitle.setText(tip.getTitle());
            txtTipDescription.setText(tip.getDescription());

            boolean isExpanded = tip.isExpanded();
            expandableLayout.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
            imgArrow.setRotation(isExpanded ? 180 : 0);

            titleLayout.setOnClickListener(v -> {
                tip.setExpanded(!isExpanded);
                notifyItemChanged(getAdapterPosition());
            });
        }
    }
}
