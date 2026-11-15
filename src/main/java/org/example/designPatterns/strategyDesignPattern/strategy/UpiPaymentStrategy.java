package org.example.designPatterns.strategyDesignPattern.strategy;

public class UpiPaymentStrategy implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("UPI: payment successful");
    }
}
