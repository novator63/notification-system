import model.NotificationType;
import service.NotificationService;
import model.NotificationRequest;
import model.NotificationResponse;
import exception.InvalidRequestException;

public class Main {
    
    public static void main(String[] args) {
        
        NotificationRequest notificationRequest = new NotificationRequest(
            NotificationType.SMS,
            "@notaperfect_solider",
            "SMS notification message"
        );

        NotificationService notificationService = new NotificationService();
        
        try {
            NotificationResponse response = notificationService.sendRequest(notificationRequest);
            System.out.println(response.getMessage());
        }
        catch (InvalidRequestException e) {
            System.err.println(e.getMessage());
        }

    }
}
