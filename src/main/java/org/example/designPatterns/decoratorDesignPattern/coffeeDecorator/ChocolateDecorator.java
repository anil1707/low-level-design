package org.example.designPatterns.decoratorDesignPattern.coffeeDecorator;

import org.example.designPatterns.decoratorDesignPattern.coffee.Coffee;

public class ChocolateDecorator extends CoffeeDecorator{
    public ChocolateDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + chocolate";
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 30;
    }
}
