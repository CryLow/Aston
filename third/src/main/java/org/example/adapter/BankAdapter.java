package org.example.adapter;

public class BankAdapter implements ModernPaymentProcessor {
    private final LegacyBankSystem legacyBankSystem;

    public BankAdapter(LegacyBankSystem legacyBankSystem) {
        this.legacyBankSystem = legacyBankSystem;
    }

    @Override
    public void pay(double amount) {
        legacyBankSystem.makeTransfer(amount);
    }
}