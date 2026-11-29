package patterns.behavioural.state;

public interface State {
    void next(TrafficLight trafficLight);
    String currentState();
    int getDuration();
}
