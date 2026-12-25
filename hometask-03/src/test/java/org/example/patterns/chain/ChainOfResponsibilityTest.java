package org.example.patterns.chain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ChainOfResponsibilityTest {
    private Handler createChain() {
        Handler auth = new AuthenticationHandler();
        Handler validation = new ValidationHandler();
        auth.setNext(validation).setNext(new ProcessingHandler());
        return auth;
    }

    @Test
    void passesRequestWhenAllChecksSucceed() {
        assertTrue(createChain().handle(new Request(true, true, "order")));
    }

    @Test
    void stopsWhenAuthenticationFails() {
        assertFalse(createChain().handle(new Request(false, true, "order")));
    }

    @Test
    void stopsWhenValidationFails() {
        assertFalse(createChain().handle(new Request(true, false, "order")));
    }
}
