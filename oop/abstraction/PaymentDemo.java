package oop.abstraction;

import java.util.Random;

class PaymentDemo {
    public static void main(String[] args) {
        Payment payment;

        Random random = new Random();
        int rand = random.nextInt(2);

        if (rand == 0)
            payment = new CreditCardPayment();
        else
            payment = new UPIPayment();

        payment.pay(20.20);
    }
}