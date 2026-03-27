package org.example.strategy;

public class CashPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Оплата наличными на сумму: " + amount);
    }
}
