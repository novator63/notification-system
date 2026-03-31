package sender;

import model.NotificationRequest;
import model.NotificationResponse;

public interface NotificationSender {
    NotificationResponse sendNotification(NotificationRequest notificationRequest);
}
