package patterns.behavioural.observer;

public class WhatsappObserver implements Observer {
    private String name;
    
    public WhatsappObserver(String name) {
        this.name = name;
    }
    
    @Override
    public void update(String message) {
        System.out.println(name + " received message: " + message);
    }
    
}
