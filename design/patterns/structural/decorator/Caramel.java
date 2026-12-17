package design.patterns.structural.decorator;

public class Caramel extends CoffeeDecorator {
    public Caramel(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Caramel";
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 1.99;
    }
}
