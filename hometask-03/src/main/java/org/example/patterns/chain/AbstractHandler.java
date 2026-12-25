package org.example.patterns.chain;

public abstract class AbstractHandler implements Handler {
    private Handler next;

    @Override
    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    protected boolean handleNext(Request request) {
        return next == null || next.handle(request);
    }
}
