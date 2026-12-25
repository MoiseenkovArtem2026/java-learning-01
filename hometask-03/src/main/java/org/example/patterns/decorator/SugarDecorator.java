package org.example.patterns.decorator;

public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) { super(coffee); }

    @Override
    public double cost() { return coffee.cost() + 10.0; }

    @Override
    public String description() { return coffee.description() + ", sugar"; }
}
