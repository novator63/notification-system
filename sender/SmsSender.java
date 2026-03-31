package sender;

import model.NotificationRequest;
import model.NotificationResponse;

public class SmsSender implements NotificationSender {

    @Override
    public NotificationResponse sendNotification(NotificationRequest notificationRequest) {
        String result = String.format("Message sent by phone number: %s : %s",  notificationRequest.getRecipient(), notificationRequest.getMessage());
        return new NotificationResponse(result);
    }
    
}
