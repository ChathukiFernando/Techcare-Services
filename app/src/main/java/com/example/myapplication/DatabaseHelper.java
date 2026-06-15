package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "techcare.db";
    // IMPORTANT: Increment the version number to trigger onUpgrade and recreate tables correctly.
    private static final int DATABASE_VERSION = 14;

    // Table Names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_BOOKINGS = "bookings";
    private static final String TABLE_NOTIFICATIONS = "notifications";

    // Users Table Columns
    private static final String KEY_USER_ID = "id";
    private static final String KEY_USER_EMAIL = "email";
    private static final String KEY_USER_PASSWORD = "password";

    // Bookings Table Columns
    private static final String KEY_BOOKING_ID = "id";
    private static final String KEY_BOOKING_USER_ID = "user_id";
    private static final String KEY_BOOKING_DETAILS = "details";
    private static final String KEY_BOOKING_STATUS = "status";
    private static final String KEY_BOOKING_SCHEDULED_TIME = "scheduled_time";

    // Notifications Table Columns
    private static final String KEY_NOTIFICATION_ID = "id";
    private static final String KEY_NOTIFICATION_USER_ID = "user_id";
    private static final String KEY_NOTIFICATION_TITLE = "title";
    private static final String KEY_NOTIFICATION_MESSAGE = "message";
    private static final String KEY_NOTIFICATION_TYPE = "type";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "(" + KEY_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," + KEY_USER_EMAIL + " TEXT UNIQUE," + KEY_USER_PASSWORD + " TEXT)";
        String CREATE_BOOKINGS_TABLE = "CREATE TABLE " + TABLE_BOOKINGS + "(" + KEY_BOOKING_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," + KEY_BOOKING_USER_ID + " INTEGER," + KEY_BOOKING_DETAILS + " TEXT," + KEY_BOOKING_STATUS + " TEXT," + KEY_BOOKING_SCHEDULED_TIME + " TEXT, FOREIGN KEY(" + KEY_BOOKING_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + KEY_USER_ID + "))";
        String CREATE_NOTIFICATIONS_TABLE = "CREATE TABLE " + TABLE_NOTIFICATIONS + "(" + KEY_NOTIFICATION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," + KEY_NOTIFICATION_USER_ID + " INTEGER," + KEY_NOTIFICATION_TITLE + " TEXT," + KEY_NOTIFICATION_MESSAGE + " TEXT," + KEY_NOTIFICATION_TYPE + " TEXT)";

        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_BOOKINGS_TABLE);
        db.execSQL(CREATE_NOTIFICATIONS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKINGS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOTIFICATIONS);
            onCreate(db);
        }
    }

    // --- Users Methods (Correct and Complete Implementation) ---
    public boolean addUser(String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_USER_EMAIL, email.toLowerCase());
        values.put(KEY_USER_PASSWORD, password); // In a real app, you should HASH the password!
        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    public long checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        long userId = -1;
        Cursor cursor = null;
        try {
            String[] columns = {KEY_USER_ID};
            String selection = KEY_USER_EMAIL + " = ? AND " + KEY_USER_PASSWORD + " = ?";
            String[] selectionArgs = {email.toLowerCase(), password};
            cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                userId = cursor.getLong(cursor.getColumnIndexOrThrow(KEY_USER_ID));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return userId;
    }

    // --- Booking Methods (Correct and Complete Implementation) ---
    public void addBooking(Booking booking, long userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_BOOKING_USER_ID, userId);
        values.put(KEY_BOOKING_DETAILS, booking.getDetails());
        values.put(KEY_BOOKING_STATUS, booking.getStatus());
        values.put(KEY_BOOKING_SCHEDULED_TIME, booking.getScheduledTime());
        db.insert(TABLE_BOOKINGS, null, values);
    }

    public List<Booking> getAllBookings(long userId) {
        List<Booking> bookingList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            String query = "SELECT * FROM " + TABLE_BOOKINGS + " WHERE " + KEY_BOOKING_USER_ID + " = ? ORDER BY " + KEY_BOOKING_ID + " DESC";
            cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});

            if (cursor.moveToFirst()) {
                do {
                    long id = cursor.getLong(cursor.getColumnIndexOrThrow(KEY_BOOKING_ID));
                    String details = cursor.getString(cursor.getColumnIndexOrThrow(KEY_BOOKING_DETAILS));
                    String status = cursor.getString(cursor.getColumnIndexOrThrow(KEY_BOOKING_STATUS));
                    String time = cursor.getString(cursor.getColumnIndexOrThrow(KEY_BOOKING_SCHEDULED_TIME));
                    bookingList.add(new Booking(id, details, status, time));
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return bookingList;
    }

    // --- Notification Methods (Correct and Complete Implementation) ---
    public void addNotification(Notification notification, Long userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NOTIFICATION_TITLE, notification.getTitle());
        values.put(KEY_NOTIFICATION_MESSAGE, notification.getMessage());
        values.put(KEY_NOTIFICATION_TYPE, notification.getType().name());
        if (userId != null) {
            values.put(KEY_NOTIFICATION_USER_ID, userId);
        } else {
            values.putNull(KEY_NOTIFICATION_USER_ID);
        }
        db.insert(TABLE_NOTIFICATIONS, null, values);
    }

    public List<Notification> getNotificationsForUser(long userId) {
        List<Notification> notifications = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            String query = "SELECT * FROM " + TABLE_NOTIFICATIONS + " WHERE " + KEY_NOTIFICATION_USER_ID + " = ? OR " + KEY_NOTIFICATION_USER_ID + " IS NULL ORDER BY " + KEY_NOTIFICATION_ID + " DESC";
            cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});
            if (cursor.moveToFirst()) {
                do {
                    String title = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NOTIFICATION_TITLE));
                    String message = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NOTIFICATION_MESSAGE));
                    String typeStr = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NOTIFICATION_TYPE));
                    Notification.NotificationType type = Notification.NotificationType.valueOf(typeStr);
                    notifications.add(new Notification(type, title, message));
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return notifications;
    }
}
