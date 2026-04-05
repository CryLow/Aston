package org.example.strategy;

public final class StrategyDemo {
    private StrategyDemo() {}

    public static void run() {
        System.out.println("Strategy");

        Order order = new Order(1000);

        order.setPaymentStrategy(new SbPPaymentStrategy());
        order.pay();

        order.setPaymentStrategy(new CardPaymentStrategy());
        order.pay();

        order.setPaymentStrategy(new CashPaymentStrategy());
        order.pay();
    }
}
