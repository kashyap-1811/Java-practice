package design.patterns.behavioural.state;

public class TrafficLight {
    private LightState lightState = new RedState();

    public void setState(LightState lightState) {
        this.lightState = lightState;
    }

    public void next() {
        lightState.next(this);
    }
}
