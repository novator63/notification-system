package service;

import exception.InvalidRequestException;
import factory.EmailSenderFactory;
import factory.NotificationSenderFactory;
import factory.PushSenderFactory;
import factory.SmsSenderFactory;
import model.NotificationRequest;
import model.NotificationResponse;
import sender.NotificationSender;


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

        NotificationSenderFactory notificationSenderFactory; 
        NotificationSender notificationSender;

        switch (notificationRequest.getType()) {
            case EMAIL:
                notificationSenderFactory = new EmailSenderFactory();
                notificationSender = notificationSenderFactory.createSender();
                return notificationSender.sendNotification(notificationRequest);
            case PUSH:
                notificationSenderFactory = new PushSenderFactory();
                notificationSender = notificationSenderFactory.createSender();
                return notificationSender.sendNotification(notificationRequest);
            case SMS:
                notificationSenderFactory = new SmsSenderFactory();
                notificationSender = notificationSenderFactory.createSender();
                return notificationSender.sendNotification(notificationRequest);
            default:
                throw new InvalidRequestException("Unknown type");
        }
    }
}