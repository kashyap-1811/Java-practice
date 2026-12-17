package design.patterns.behavioural.strategy;

public class Checkout {
    private PaymentGateway strategy;

    // The user picks the payment method
    public void setPaymentMethod(PaymentGateway strategy) {
        this.strategy = strategy;
    }

    public void payBill(int amount) {
        strategy.pay(amount);   // Checkout doesn't care HOW the payment happens
    }
}
