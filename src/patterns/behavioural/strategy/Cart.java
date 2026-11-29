package patterns.behavioural.strategy;

public class Cart {
    private PaymentStrategy paymentStrategy;
    
    public Cart(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }
    
    public void checkout(double amount){
        paymentStrategy.pay(amount);
    }
}
