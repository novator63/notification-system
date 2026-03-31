package model;

public class NotificationRequest {
    private final NotificationType notificationType;
    private final String message;
    private final RecipientType recipientType;

    public NotificationRequest(NotificationType notificationType, String message, RecipientType recipientType)
    {
        this.notificationType = notificationType;
        this.message = message;
        this.recipientType = recipientType;
    }

    public NotificationType getType()
    {
        return notificationType;
    }

        public String getMessage()
    {
        return message;
    }

        public RecipientType getRecipient()
    {
        return recipientType;
    }
}
