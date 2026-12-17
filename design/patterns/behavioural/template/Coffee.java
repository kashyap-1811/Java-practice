package design.patterns.behavioural.template;

public class Coffee extends Drink {
    @Override
    protected void addMain() {
        System.out.println("Add Coffee");
    }
}
