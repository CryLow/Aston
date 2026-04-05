package org.example.strategy;

public class SbPPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Оплата по СБП на сумму: " + amount);
    }
}
