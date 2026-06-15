package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    Button btnMyBooking, btnMyProfile, btnRequestServices, btnSupportAndTips, btnNotification, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnMyBooking = findViewById(R.id.btnMyBooking);
        btnMyProfile = findViewById(R.id.btnMyProfile);
        btnRequestServices = findViewById(R.id.btnRequestServices);
        btnSupportAndTips = findViewById(R.id.btnSupportAndTips);
        btnNotification = findViewById(R.id.btnNotification);
        btnLogout = findViewById(R.id.btnLogout);

        btnMyBooking.setOnClickListener(v -> startActivity(new Intent(this, BookingActivity.class)));
        btnMyProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        btnRequestServices.setOnClickListener(v -> startActivity(new Intent(this, RequestServicesActivity.class)));
        btnSupportAndTips.setOnClickListener(v -> startActivity(new Intent(this, SupportTipsActivity.class)));
        btnNotification.setOnClickListener(v -> startActivity(new Intent(this, NotificationActivity.class)));

        btnLogout.setOnClickListener(v -> logoutUser());
    }

    private void logoutUser() {
        // Clear login status from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences(LoginActivity.SHARED_PREFS_LOGIN, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();

        // Redirect to LoginActivity
        Intent intent = new Intent(this, LoginActivity.class);
        // Clear the activity stack so the user can't go back to the dashboard
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
