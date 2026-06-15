package com.example.myapplication;

public class Booking {

    private long id;
    private String details;
    private String status;
    private String scheduledTime;

    public Booking(long id, String details, String status, String scheduledTime) {
        this.id = id;
        this.details = details;
        this.status = status;
        this.scheduledTime = scheduledTime;
    }

    public Booking(String details, String status, String scheduledTime) {
        this.details = details;
        this.status = status;
        this.scheduledTime = scheduledTime;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(String scheduledTime) {
        this.scheduledTime = scheduledTime;
    }
}
