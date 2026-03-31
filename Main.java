import model.NotificationType;
import model.RecipientType;
import model.NotificationRequest;

public class Main {
    
    public static void main(String[] args) {
        
        NotificationRequest notificationRequest = new NotificationRequest(
            NotificationType.PUSH,
            "Push notification message",
            RecipientType.userId
        );
    }
}
