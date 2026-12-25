package org.example.patterns.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StrategyTest {
    @Test
    void checkoutDelegatesPaymentToSelectedStrategy() {
        PaymentStrategy strategy = amount -> assertEquals(250.0, amount);
        Checkout checkout = new Checkout(strategy);

        assertDoesNotThrow(() -> checkout.pay(250.0));
    }

    @Test
    void cardPaymentRejectsNonPositiveAmount() {
        assertThrows(IllegalArgumentException.class, () -> new CardPayment().pay(0));
    }
}
