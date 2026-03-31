package factory;

import sender.EmailSender;
import sender.NotificationSender;

public class EmailSenderFactory extends NotificationSenderFactory {
    
    @Override
    public NotificationSender createSender() {
        return new EmailSender();
    }
}
