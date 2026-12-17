package design.patterns.behavioural.strategy;

public class UPI implements PaymentGateway {
    @Override
    public void pay(int price) {
        System.out.println("₹" + price + " payed using UPI");
    }
}
