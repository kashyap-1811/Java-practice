package design.patterns.structural.decorator;

public class Chocolate extends CoffeeDecorator {
    public Chocolate(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Chocolate";
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 0.99;
    }
}
