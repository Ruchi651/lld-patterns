package patterns.factory;

public class SMSNotification implements Notification{
    public  void send(String message){
        System.out.println("Sending SMS Notification");
    }
}
