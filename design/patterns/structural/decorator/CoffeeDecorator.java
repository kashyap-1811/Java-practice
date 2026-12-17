package design.patterns.structural.decorator;

// A decorator IS a Coffee and also HAS a Coffee inside it
public abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}
