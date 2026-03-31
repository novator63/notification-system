package factory;
import sender.NotificationSender;

public abstract class NotificationSenderFactory {
    public abstract NotificationSender createSender();
}
