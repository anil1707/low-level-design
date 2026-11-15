package org.example.designPatterns.decoratorDesignPattern.coffeeDecorator;

import org.example.designPatterns.decoratorDesignPattern.coffee.Coffee;

public class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription(){
        return coffee.getDescription() + " + milk";
    }

    @Override
    public double getPrice(){
        return coffee.getPrice() + 20;
    }
}
