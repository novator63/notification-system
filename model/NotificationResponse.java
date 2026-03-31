package model;

public class NotificationResponse {
    private final String message;

    public NotificationResponse(String message)
    {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}