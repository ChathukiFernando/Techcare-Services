package com.example.myapplication;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import java.util.List;

public class BookingAdapter extends ArrayAdapter<Booking> {

    public BookingAdapter(@NonNull Context context, List<Booking> bookings) {
        super(context, 0, bookings);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_booking, parent, false);
        }

        Booking booking = getItem(position);

        TextView txtBookingService = convertView.findViewById(R.id.txtBookingService);
        TextView txtBookingTime = convertView.findViewById(R.id.txtBookingTime);
        TextView txtBookingStatus = convertView.findViewById(R.id.txtBookingStatus);

        if (booking != null) {
            txtBookingService.setText(booking.getDetails());
            txtBookingTime.setText("Scheduled for: " + booking.getScheduledTime());
            txtBookingStatus.setText(booking.getStatus());

            // Set status color
            int colorResId;
            switch (booking.getStatus()) {
                case "Under Repair":
                    colorResId = R.color.status_in_progress;
                    break;
                case "Ready for Pickup":
                    colorResId = R.color.status_completed;
                    break;
                case "Received":
                default:
                    colorResId = R.color.status_received;
                    break;
            }
            txtBookingStatus.setBackgroundColor(ContextCompat.getColor(getContext(), colorResId));
        }

        return convertView;
    }
}
