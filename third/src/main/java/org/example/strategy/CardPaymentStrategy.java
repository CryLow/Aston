package org.example.strategy;

public class CardPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount){
        System.out.println("Оплата картой на сумму: " + amount);
    }
}
