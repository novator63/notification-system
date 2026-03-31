package model;

public class NotificationRequest {
    private final NotificationType notificationType;
    private final String recipient;
    private final String message;

    public NotificationRequest(NotificationType notificationType, String recipient, String message)
    {
        this.notificationType = notificationType;
        this.recipient = recipient;
        this.message = message;
    }

    public NotificationType getType()
    {
        return notificationType;
    }

        public String getMessage()
    {
        return message;
    }

        public String getRecipient()
    {
        return recipient;
    }
}
