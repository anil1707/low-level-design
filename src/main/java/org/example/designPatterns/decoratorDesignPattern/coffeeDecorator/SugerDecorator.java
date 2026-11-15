package org.example.designPatterns.decoratorDesignPattern.coffeeDecorator;

import org.example.designPatterns.decoratorDesignPattern.coffee.Coffee;

public class SugerDecorator extends CoffeeDecorator{
    public SugerDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Sugar";
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 10;
    }
}
