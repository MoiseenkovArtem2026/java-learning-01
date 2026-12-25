package org.example.patterns.strategy;

import java.util.Objects;

public class Checkout {
    private final PaymentStrategy paymentStrategy;

    public Checkout(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = Objects.requireNonNull(paymentStrategy);
    }

    public void pay(double amount) {
        paymentStrategy.pay(amount);
    }
}
