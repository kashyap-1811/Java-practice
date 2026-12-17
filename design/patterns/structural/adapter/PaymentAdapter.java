package design.patterns.structural.adapter;

public class PaymentAdapter implements PaymentGateway {
    private final ThirdPartyPaymentSDK thirdPartyPaymentSDK = new ThirdPartyPaymentSDK();

    @Override
    public void pay(int rupees) {
        thirdPartyPaymentSDK.makePayment((long) rupees * 100);
    }
}
