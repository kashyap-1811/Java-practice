package design.patterns.creational.abstractfactory;

public class LightTextBox implements TextBox {
    @Override
    public void show() {
        System.out.println("LightTextBox");
    }
}
