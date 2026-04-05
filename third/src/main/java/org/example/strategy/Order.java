package org.example.strategy;

public class Order {
    private final double amount;
    private PaymentStrategy paymentStrategy;

    public  Order(double amount) {
        this.amount = amount;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void pay(){
        if(paymentStrategy == null){
            throw  new IllegalStateException("Стратегия оплаты не выбрана");
        }
        paymentStrategy.pay(amount);
    }
}
