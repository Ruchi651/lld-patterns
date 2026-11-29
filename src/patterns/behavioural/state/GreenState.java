package patterns.behavioural.state;

public class GreenState implements State {
    private static final int DURATION = 30; // Duration in seconds

    @Override
    public void next(TrafficLight trafficLight) {
        trafficLight.setState(new YellowState());
    }

    @Override
    public String currentState() {
        return "Green";
    }

    @Override
    public int getDuration() {
        return DURATION;
    }

}
