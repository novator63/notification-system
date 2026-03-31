package factory;

import sender.NotificationSender;
import sender.PushSender;

public class PushSenderFactory extends NotificationSenderFactory{
    
        @Override
    public NotificationSender createSender() {
        return new PushSender();
    }
}
