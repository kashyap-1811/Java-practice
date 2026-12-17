package design.patterns.structural.facade;

public class Payment {
    public void charge(int amount) {
        System.out.println("Payment: Rs." + amount + " charged");
    }
}
