package design.patterns.behavioural.strategy;

public class Main {
    public static void main(String[] args) {
        Checkout checkout = new Checkout();

        checkout.setPaymentMethod(new UPI());
        checkout.payBill(500);
    }
}
