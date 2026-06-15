package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RequestServicesActivity extends AppCompatActivity {

    RecyclerView recyclerServices;
    Button btnProceedToBooking;
    ServiceAdapter serviceAdapter;

    String[] services = {
            "Smartphone - Screen Replacement",
            "Smartphone - Battery Issue",
            "Laptop - Not Charging",
            "Laptop - Software Installation",
            "Television - Display Issue",
            "Air Conditioner - Not Cooling",
            "Refrigerator - Cooling Problem",
            "Washing Machine - Drum Issue"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_services);

        recyclerServices = findViewById(R.id.recyclerServices);
        btnProceedToBooking = findViewById(R.id.btnProceedToBooking);

        serviceAdapter = new ServiceAdapter(services);
        recyclerServices.setAdapter(serviceAdapter);

        btnProceedToBooking.setOnClickListener(v -> {
            ArrayList<String> selectedServices = serviceAdapter.getSelectedServices();

            if (!selectedServices.isEmpty()) {
                Intent intent = new Intent(RequestServicesActivity.this, BookingFormActivity.class);
                intent.putStringArrayListExtra("selectedServices", selectedServices);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Please select at least one service.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
