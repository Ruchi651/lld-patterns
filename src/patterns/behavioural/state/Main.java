package patterns.behavioural.state;

public class Main {
    public static void main(String[] args){
        TrafficLight trafficLight = new TrafficLight(new RedState());
        
        for(int i=0; i<5; i++){
            System.out.println("Current State: " + trafficLight.getCurrentState() + ", Duration: " + trafficLight.getDuration() + " seconds");
            trafficLight.changeState();
        }
    }
    
}
