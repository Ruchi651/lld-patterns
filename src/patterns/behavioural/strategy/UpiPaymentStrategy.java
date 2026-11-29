package patterns.behavioural.strategy;

public class UpiPaymentStrategy implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paying " + amount + " using UPI Payment");
    }
}
