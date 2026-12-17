package design.patterns.behavioural.visitor;

public interface Item {
    void accept(Visitor visitor);
}
