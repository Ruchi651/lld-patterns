package patterns.behavioural.state;

public class TrafficLight {
    private State state;
    
    public TrafficLight(State state){
        this.state = state;
    }
    
    public void changeState(){
        state.next(this);
    }
    
    public void setState(State state){
        this.state = state;
    }
    
    public String getCurrentState(){
        return state.currentState();
    }
    
    public int getDuration(){
        return state.getDuration();
    }
    
}
