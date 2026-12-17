package design.patterns.behavioural.visitor;

public class Book implements Item {
    int price = 100;

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
