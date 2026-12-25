package org.example.patterns.chain;

public class ProcessingHandler extends AbstractHandler {
    @Override
    public boolean handle(Request request) {
        return request.payload() != null && !request.payload().isBlank();
    }
}
