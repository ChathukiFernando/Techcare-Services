package com.example.myapplication;

import java.util.ArrayList;
import java.util.List;

public class BookingData {

    private static final List<String> bookings = new ArrayList<>();

    public static List<String> getBookings() {
        return bookings;
    }

    public static void addBooking(String service) {
        bookings.add(service);
    }
}
