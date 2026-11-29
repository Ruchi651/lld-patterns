package patterns.behavioural.observer;

public class Main {
    public static void main(String[] args) {
        Stock subject = new Stock("AAPL", 150.0);
        
        Observer observer1 = new EmailObserver("Alice");
        Observer observer2 = new WhatsappObserver("Bob");
        
        subject.subscribe(observer1);
        subject.subscribe(observer2);
        subject.setPrice(160.0);
        
        subject.unsubscribe(observer1);
        subject.setPrice(150.0);
    }
    
}
