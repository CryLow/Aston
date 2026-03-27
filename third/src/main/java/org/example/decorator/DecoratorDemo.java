package org.example.decorator;

public final class DecoratorDemo {

    private DecoratorDemo() {}

    public static void run() {
        System.out.println("Decorator");

        Notifier notifier = new SmsNotifierDecorator(
                new EmailNotifierDecorator(
                        new BasicNotifier()
                )
        );

        notifier.send("Заказ оформлен");
    }
}