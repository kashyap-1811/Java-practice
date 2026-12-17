package design.patterns.creational.abstractfactory;

public class DarkTextBox implements TextBox {
    @Override
    public void show() {
        System.out.println("DarkTextBox");
    }
}
