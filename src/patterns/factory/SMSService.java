package patterns.factory;

public class SMSService extends NotificationService {
    public Notification createNotification(){
        return new SMSNotification();
    }
}
