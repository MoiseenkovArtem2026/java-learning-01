package org.example.patterns.chain;

public record Request(boolean authenticated, boolean valid, String payload) {
}
