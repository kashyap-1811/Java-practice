package design.patterns.behavioural.state;

public class YellowState implements LightState {
    @Override
    public void next(TrafficLight trafficLight) {
        System.out.println("YELLOW: WAIT");
        trafficLight.setState(new RedState());
    }
}
