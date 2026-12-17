package design.patterns.creational.abstractfactory;

public class LightButton implements Button {
    @Override
    public void show() {
        System.out.println("LightButton");
    }
}
