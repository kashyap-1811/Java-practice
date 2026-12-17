package design.patterns.behavioural.template;

public class Tea extends Drink {
    @Override
    protected void addMain() {
        System.out.println("Add Tea");
    }
}
