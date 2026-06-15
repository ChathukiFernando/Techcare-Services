package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class BookingActivity extends AppCompatActivity {

    ListView listBookings;
    TextView txtNoBookings;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_page);

        dbHelper = new DatabaseHelper(this);
        listBookings = findViewById(R.id.listBookings);
        txtNoBookings = findViewById(R.id.txtNoBookings);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserBookings();
    }

    private void loadUserBookings() {
        long userId = getLoggedInUserId();
        if (userId == -1) {
            // If not logged in, show no bookings
            listBookings.setVisibility(View.GONE);
            txtNoBookings.setVisibility(View.VISIBLE);
            txtNoBookings.setText("Please log in to see your bookings.");
            return;
        }

        List<Booking> userBookings = dbHelper.getAllBookings(userId);

        if (userBookings.isEmpty()) {
            listBookings.setVisibility(View.GONE);
            txtNoBookings.setVisibility(View.VISIBLE);
            txtNoBookings.setText("You have no bookings yet.");
        } else {
            listBookings.setVisibility(View.VISIBLE);
            txtNoBookings.setVisibility(View.GONE);
            BookingAdapter adapter = new BookingAdapter(this, userBookings);
            listBookings.setAdapter(adapter);
        }
    }

    private long getLoggedInUserId() {
        SharedPreferences sharedPreferences = getSharedPreferences(LoginActivity.SHARED_PREFS_LOGIN, Context.MODE_PRIVATE);
        return sharedPreferences.getLong(LoginActivity.USER_ID_KEY, -1);
    }
}
