package patterns.behavioural.strategy;

public class WalletPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paying " + amount + " using Wallet Payment");
    }
    
}
