package patterns.behavioural.state;

public class BlinkingYellowState implements State {
    private static final int DURATION = 2; // Duration in seconds

    @Override
    public void next(TrafficLight trafficLight) {
        trafficLight.setState(new RedState());
    }

    @Override
    public String currentState() {
        return "Blinking Yellow";
    }

    @Override
    public int getDuration() {
        return DURATION;
    }
}
