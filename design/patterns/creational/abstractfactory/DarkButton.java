package design.patterns.creational.abstractfactory;

public class DarkButton implements Button {
    @Override
    public void show() {
        System.out.println("DarkButton");
    }
}
