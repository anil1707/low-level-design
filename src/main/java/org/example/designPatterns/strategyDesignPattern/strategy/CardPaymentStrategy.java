package org.example.designPatterns.strategyDesignPattern.strategy;

public class CardPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Card: payment successful");
    }
}
