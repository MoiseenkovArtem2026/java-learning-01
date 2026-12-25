package org.example.patterns.chain;

public class AuthenticationHandler extends AbstractHandler {
    @Override
    public boolean handle(Request request) {
        return request.authenticated() && handleNext(request);
    }
}
