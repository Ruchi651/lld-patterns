package patterns.creational.factory;

public abstract class NotificationService {
    public abstract Notification createNotification();

    public void notifyUser(String message){
        Notification n = createNotification();
        n.send(message);
    }
}
