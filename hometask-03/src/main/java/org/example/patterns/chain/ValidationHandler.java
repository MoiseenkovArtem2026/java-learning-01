package org.example.patterns.chain;

public class ValidationHandler extends AbstractHandler {
    @Override
    public boolean handle(Request request) {
        return request.valid() && handleNext(request);
    }
}
