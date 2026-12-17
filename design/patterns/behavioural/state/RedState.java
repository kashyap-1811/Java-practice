package design.patterns.behavioural.state;

public class RedState implements LightState {
    @Override
    public void next(TrafficLight trafficLight) {
        System.out.println("RED: STOP");
        trafficLight.setState(new GreenState());
    }
}
