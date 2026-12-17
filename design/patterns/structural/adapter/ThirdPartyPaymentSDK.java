package design.patterns.structural.adapter;

public class ThirdPartyPaymentSDK {
    public void makePayment(long paisa) {
        System.out.println("Payment made using Third party payment service: " + paisa + " paisa");
    }
}
