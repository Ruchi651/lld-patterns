package patterns.behavioural.state;

public class YellowState implements State {
    private static final int DURATION = 2; // Duration in seconds
    
    @Override
    public void next(TrafficLight trafficLight) {
        trafficLight.setState(new BlinkingYellowState());
    }
    
    @Override
    public String currentState() {
        return "Yellow";
    }
    
    @Override
    public int getDuration() {
        return DURATION;
    }
    
}
