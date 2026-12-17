package design.patterns.behavioural.visitor;

public class TaxVisitor implements Visitor {
    @Override
    public void visit(Book book) {
        System.out.println("Book tax (5%): Rs." + book.price * 5 / 100);
    }

    @Override
    public void visit(Food food) {
        System.out.println("Food tax (10%): Rs." + food.price * 10 / 100);
    }
}
