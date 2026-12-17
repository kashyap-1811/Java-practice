package design.patterns.structural.decorator;

public class Main {
    public static void main(String[] args) {
        Coffee c1 = new PlainCoffee();
        System.out.println(c1.getDescription() + " = $" + c1.getPrice());

        Coffee c2 = new Milk(new PlainCoffee());
        System.out.println(c2.getDescription() + " = $" + c2.getPrice());

        Coffee c3 = new Chocolate(new Milk(new PlainCoffee()));
        System.out.println(c3.getDescription() + " = $" + c3.getPrice());

        Coffee c4 = new Caramel(new Chocolate(new Milk(new PlainCoffee())));
        System.out.println(c4.getDescription() + " = $" + c4.getPrice());
    }
}
