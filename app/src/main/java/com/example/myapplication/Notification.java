package com.example.myapplication;

public class Notification {

    public enum NotificationType {
        CONFIRMATION,
        STATUS_UPDATE,
        COMPLETION,
        PROMOTION
    }

    private final NotificationType type;
    private final String title;
    private final String message;

    public Notification(NotificationType type, String title, String message) {
        this.type = type;
        this.title = title;
        this.message = message;
    }

    public NotificationType getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }
}
