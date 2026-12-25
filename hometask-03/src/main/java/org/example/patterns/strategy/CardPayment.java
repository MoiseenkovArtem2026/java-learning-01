package org.example.patterns.strategy;

public class CardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        System.out.println("Paid " + amount + " by card");
    }
}
