package org.example.adapter;

public final class AdapterDemo {

    private AdapterDemo() {}

    public static void run() {
        System.out.println("Adapter");

        ModernPaymentProcessor processor = new BankAdapter(new LegacyBankSystem());
        processor.pay(7400);
    }
}