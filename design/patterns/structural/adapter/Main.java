package design.patterns.structural.adapter;

public class Main {
    public static void main(String[] args) {
        PaymentGateway paymentGateway = new PaymentAdapter();
        paymentGateway.pay(50);
    }
}
