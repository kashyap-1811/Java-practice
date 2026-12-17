package design.patterns.creational.factory;

public abstract class NotificationSender {
    abstract Notification createNotification();

    // The common steps are written only once, here
    public void notifyUser(String message) {
        Notification n = createNotification();
        n.send(message);
    }
}
