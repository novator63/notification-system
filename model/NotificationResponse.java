package model;

public class NotificationResponse {
    private final String status;

    public NotificationResponse(String status)
    {
        this.status = status;
    }

    public String getMessage() {
        return status;
    }
}