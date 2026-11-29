package patterns.behavioural.state;

public class RedState implements State {
    private static final int DURATION = 30; // Duration in seconds
    
    @Override
    public void next(TrafficLight trafficLight) {
        trafficLight.setState(new GreenState());
    }
    
    @Override
    public String currentState() {
        return "Red";
    }
    
    @Override
    public int getDuration() {
        return DURATION;
    }
    
}
