package factory;

import sender.NotificationSender;
import sender.SmsSender;

public class SmsSenderFactory extends NotificationSenderFactory{
        @Override
    public NotificationSender createSender() {
        return new SmsSender();
    }
}
