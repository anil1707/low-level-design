package org.example.designPatterns.decoratorDesignPattern.coffee;

public class BasicCoffee implements Coffee{
    @Override
    public String getDescription() {
        return "Basic Coffee";
    }

    @Override
    public double getPrice() {
        return 50;
    }
}
