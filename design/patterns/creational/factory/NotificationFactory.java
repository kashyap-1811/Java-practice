package design.patterns.creational.factory;

public class NotificationFactory {
    public static Notification create(NotificationType type) {
        if (type == NotificationType.EMAIL) {
            return new EmailNotification();
        } else if (type == NotificationType.SMS) {
            return new SmsNotification();
        }
        throw new IllegalArgumentException("Invalid Notification Type");
    }
}
