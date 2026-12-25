package org.example.patterns.decorator;

public class SimpleCoffee implements Coffee {
    @Override
    public double cost() { return 100.0; }

    @Override
    public String description() { return "Coffee"; }
}
