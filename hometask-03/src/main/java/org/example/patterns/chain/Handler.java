package org.example.patterns.chain;

public interface Handler {
    Handler setNext(Handler next);
    boolean handle(Request request);
}
