package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder> {

    private final List<Notification> notifications;
    private final Context context;

    public NotificationAdapter(Context context, List<Notification> notifications) {
        this.context = context;
        this.notifications = notifications;
    }

    @NonNull
    @Override
    public NotificationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item_notification, parent, false);
        return new NotificationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotificationViewHolder holder, int position) {
        Notification notification = notifications.get(position);

        holder.txtNotificationTitle.setText(notification.getTitle());
        holder.txtNotificationMessage.setText(notification.getMessage());

        int iconResId;
        switch (notification.getType()) {
            case CONFIRMATION:
                iconResId = R.drawable.ic_booking_confirmed;
                break;
            case STATUS_UPDATE:
                iconResId = R.drawable.ic_status_update;
                break;
            case COMPLETION:
                iconResId = R.drawable.ic_completion_alert;
                break;
            case PROMOTION:
                iconResId = R.drawable.ic_promotional_offer;
                break;
            default:
                iconResId = android.R.drawable.ic_dialog_info; // A default icon
                break;
        }
        holder.imgNotificationIcon.setImageDrawable(ContextCompat.getDrawable(context, iconResId));
    }

    @Override
    public int getItemCount() {
        return notifications.size();
    }

    static class NotificationViewHolder extends RecyclerView.ViewHolder {
        ImageView imgNotificationIcon;
        TextView txtNotificationTitle;
        TextView txtNotificationMessage;

        public NotificationViewHolder(@NonNull View itemView) {
            super(itemView);
            imgNotificationIcon = itemView.findViewById(R.id.imgNotificationIcon);
            txtNotificationTitle = itemView.findViewById(R.id.txtNotificationTitle);
            txtNotificationMessage = itemView.findViewById(R.id.txtNotificationMessage);
        }
    }
}
