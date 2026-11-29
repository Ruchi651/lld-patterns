package patterns.creational.factory;

public class EmailService extends NotificationService {
    public Notification createNotification(){
        return new EmailNotification();
    }
}
