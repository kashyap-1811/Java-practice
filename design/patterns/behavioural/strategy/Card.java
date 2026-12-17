package design.patterns.behavioural.strategy;

public class Card implements PaymentGateway {
    @Override
    public void pay(int price) {
        System.out.println("₹" + price + " payed using Card payment");
    }
}
