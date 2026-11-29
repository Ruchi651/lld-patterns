package patterns.factory;

public class EmailNotification implements Notification{
    public void send(String message) {
        System.out.println("Sending Email Notification");     
    }
}
