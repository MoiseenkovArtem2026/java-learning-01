package org.example.patterns.decorator;

public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) { super(coffee); }

    @Override
    public double cost() { return coffee.cost() + 30.0; }

    @Override
    public String description() { return coffee.description() + ", milk"; }
}
