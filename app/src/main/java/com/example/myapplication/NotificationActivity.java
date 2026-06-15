package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NotificationActivity extends AppCompatActivity {

    RecyclerView recyclerNotifications;
    NotificationAdapter notificationAdapter;
    DatabaseHelper dbHelper;
    TextView txtNoNotifications;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        dbHelper = new DatabaseHelper(this);
        recyclerNotifications = findViewById(R.id.recyclerNotifications);
        txtNoNotifications = findViewById(R.id.txtNoNotifications);
        recyclerNotifications.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh notifications every time the user comes to this screen
        loadNotifications();
    }

    private void loadNotifications() {
        long userId = getLoggedInUserId();
        if (userId == -1) {
            // Should not happen if the user is logged in, but as a safeguard:
            recyclerNotifications.setVisibility(View.GONE);
            if (txtNoNotifications != null) {
                txtNoNotifications.setVisibility(View.VISIBLE);
                txtNoNotifications.setText("Please log in to see notifications.");
            }
            return;
        }

        List<Notification> notifications = dbHelper.getNotificationsForUser(userId);

        if (notifications.isEmpty()) {
            recyclerNotifications.setVisibility(View.GONE);
            if (txtNoNotifications != null) {
                txtNoNotifications.setVisibility(View.VISIBLE);
                txtNoNotifications.setText("You have no notifications yet.");
            }
        } else {
            recyclerNotifications.setVisibility(View.VISIBLE);
            if (txtNoNotifications != null) {
                txtNoNotifications.setVisibility(View.GONE);
            }
            notificationAdapter = new NotificationAdapter(this, notifications);
            recyclerNotifications.setAdapter(notificationAdapter);
        }
    }

    private long getLoggedInUserId() {
        SharedPreferences sharedPreferences = getSharedPreferences(LoginActivity.SHARED_PREFS_LOGIN, Context.MODE_PRIVATE);
        return sharedPreferences.getLong(LoginActivity.USER_ID_KEY, -1);
    }
}
