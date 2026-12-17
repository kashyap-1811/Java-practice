package design.patterns.behavioural.state;

public class GreenState implements LightState {
    @Override
    public void next(TrafficLight trafficLight) {
        System.out.println("GREEN: GO");
        trafficLight.setState(new YellowState());
    }
}
