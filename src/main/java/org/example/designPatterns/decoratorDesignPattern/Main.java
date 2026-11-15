package org.example.designPatterns.decoratorDesignPattern;

import org.example.designPatterns.decoratorDesignPattern.coffee.BasicCoffee;
import org.example.designPatterns.decoratorDesignPattern.coffee.Coffee;
import org.example.designPatterns.decoratorDesignPattern.coffeeDecorator.ChocolateDecorator;
import org.example.designPatterns.decoratorDesignPattern.coffeeDecorator.MilkDecorator;

public class Main {
    public static void main(String[] args) {
         Coffee basicCoffee = new BasicCoffee();

        Coffee addMilk = new MilkDecorator(basicCoffee);

        Coffee extraChocolate = new ChocolateDecorator(addMilk);

        System.out.println("Basic ---> price: " + basicCoffee.getPrice() + " and description: " + basicCoffee.getDescription());
        System.out.println("Milk -----> price: " + addMilk.getPrice() + " and description: " + addMilk.getDescription());

        System.out.println("Chocolate + Milk -----> price: " + extraChocolate.getPrice() + " and description: " + extraChocolate.getDescription());
    }
}
