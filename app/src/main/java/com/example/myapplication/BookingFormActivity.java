package com.example.myapplication;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class BookingFormActivity extends AppCompatActivity {

    TextView txtSelectedServices, txtSelectedTime;
    EditText edtIssueDescription;
    RadioGroup rgServiceMethod;
    ImageButton btnShowPicker;
    Button btnSubmitBooking;
    DatabaseHelper dbHelper;

    private Calendar selectedDateTime = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_form);

        dbHelper = new DatabaseHelper(this);
        txtSelectedServices = findViewById(R.id.txtSelectedServices);
        txtSelectedTime = findViewById(R.id.txtSelectedTime);
        edtIssueDescription = findViewById(R.id.edtIssueDescription);
        rgServiceMethod = findViewById(R.id.rgServiceMethod);
        btnShowPicker = findViewById(R.id.btnShowPicker);
        btnSubmitBooking = findViewById(R.id.btnSubmitBooking);

        Intent intent = getIntent();
        ArrayList<String> selectedServices = intent.getStringArrayListExtra("selectedServices");

        if (selectedServices != null && !selectedServices.isEmpty()) {
            StringBuilder servicesText = new StringBuilder();
            for (String service : selectedServices) {
                servicesText.append("- ").append(service).append("\n");
            }
            txtSelectedServices.setText(servicesText.toString());
        }

        btnShowPicker.setOnClickListener(v -> showDateTimePicker());

        btnSubmitBooking.setOnClickListener(v -> {
            String issue = edtIssueDescription.getText().toString().trim();
            int selectedMethodId = rgServiceMethod.getCheckedRadioButtonId();

            if (issue.isEmpty() || selectedMethodId == -1 || selectedDateTime == null) {
                Toast.makeText(this, "Please fill all fields and select a time.", Toast.LENGTH_SHORT).show();
                return;
            }

            long userId = getLoggedInUserId();
            if (userId == -1) {
                Toast.makeText(this, "Error: Not logged in.", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedRadioButton = findViewById(selectedMethodId);
            String serviceMethod = selectedRadioButton.getText().toString();
            String scheduledTime = txtSelectedTime.getText().toString();

            if (selectedServices != null && !selectedServices.isEmpty()) {
                String allServices = String.join(", ", selectedServices);
                String finalBookingDetails = allServices + " (" + serviceMethod + "): " + issue;

                Booking booking = new Booking(finalBookingDetails, "Received", scheduledTime);
                dbHelper.addBooking(booking, userId);

                Notification notification = new Notification(Notification.NotificationType.CONFIRMATION, "Booking Successful", "Your booking for " + allServices + " has been placed.");
                dbHelper.addNotification(notification, userId);

                Toast.makeText(this, "Booking submitted successfully!", Toast.LENGTH_LONG).show();

                Intent i = new Intent(this, DashboardActivity.class);
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(i);
                finish();
            }
        });
    }

    private long getLoggedInUserId() {
        SharedPreferences sharedPreferences = getSharedPreferences(LoginActivity.SHARED_PREFS_LOGIN, Context.MODE_PRIVATE);
        return sharedPreferences.getLong(LoginActivity.USER_ID_KEY, -1);
    }

    private void showDateTimePicker() {
        final Calendar currentDate = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            selectedDateTime = Calendar.getInstance();
            selectedDateTime.set(year, month, dayOfMonth);
            new TimePickerDialog(this, (view1, hourOfDay, minute) -> {
                selectedDateTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
                selectedDateTime.set(Calendar.MINUTE, minute);
                updateTimeTextView();
            }, currentDate.get(Calendar.HOUR_OF_DAY), currentDate.get(Calendar.MINUTE), false).show();
        }, currentDate.get(Calendar.YEAR), currentDate.get(Calendar.MONTH), currentDate.get(Calendar.DATE)).show();
    }

    private void updateTimeTextView() {
        SimpleDateFormat sdf = new SimpleDateFormat("EEE, MMM d, yyyy 'at' h:mm a", Locale.getDefault());
        txtSelectedTime.setText(sdf.format(selectedDateTime.getTime()));
    }
}
