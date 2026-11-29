package patterns.creational.factory;

public class Main {
   public static void main(String[] args){
       NotificationService service1 = new EmailService();
       service1.notifyUser("Hello World");

       NotificationService service2 = new SMSService();
       service2.notifyUser("Hello World from 2nd service");
   }
}
