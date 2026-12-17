package design.patterns.behavioural.visitor;

public class Main {
    public static void main(String[] args) {
        Item[] cart = {new Book(), new Food()};
        Visitor tax = new TaxVisitor();

        for (Item item : cart) {
            item.accept(tax);
        }
    }
}
