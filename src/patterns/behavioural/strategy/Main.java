package patterns.behavioural.strategy;

public class Main {
    public static void main(String[] args){
        Cart cart1 = new Cart(new WalletPayment());
        cart1.checkout(100.0);
        
        Cart cart2 = new Cart(new UpiPaymentStrategy());
        cart2.checkout(200.0);
    }
}
