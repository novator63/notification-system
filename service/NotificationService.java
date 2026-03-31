package service;

import exception.InvalidRequestException;
import model.NotificationRequest;
import model.NotificationResponse;

public class NotificationService {

    public NotificationResponse sendRequest(NotificationRequest notificationRequest) {

        if (notificationRequest.getMessage() == null || 
            notificationRequest.getMessage().isEmpty()) {
            throw new InvalidRequestException("Invalid message");
        }
        if (notificationRequest.getRecipient() == null || 
            notificationRequest.getRecipient().isEmpty()) {
            throw new InvalidRequestException("Invalid recipient");
        }
        if (notificationRequest.getType() == null) {
            throw new InvalidRequestException("Invalid type");
        }
    }
}
