package org.example.patterns.decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DecoratorTest {
    @Test
    void decoratorsAddCostAndDescription() {
        Coffee coffee = new SugarDecorator(new MilkDecorator(new SimpleCoffee()));

        assertEquals(140.0, coffee.cost());
        assertEquals("Coffee, milk, sugar", coffee.description());
    }

    @Test
    void simpleCoffeeHasBaseCost() {
        Coffee coffee = new SimpleCoffee();

        assertEquals(100.0, coffee.cost());
        assertEquals("Coffee", coffee.description());
    }
}
