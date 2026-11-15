package org.example.designPatterns.decoratorDesignPattern.coffeeDecorator;

import org.example.designPatterns.decoratorDesignPattern.coffee.Coffee;

public abstract class CoffeeDecorator implements Coffee {

    protected Coffee coffee;
    public CoffeeDecorator(Coffee coffee){
        this.coffee = coffee;
    }
    @Override
    public String getDescription() {
        return coffee.getDescription();
    }

    @Override
    public double getPrice() {
        return coffee.getPrice();
    }
}
