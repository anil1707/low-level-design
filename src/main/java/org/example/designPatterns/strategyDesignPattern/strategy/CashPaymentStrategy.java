package org.example.designPatterns.strategyDesignPattern.strategy;

public class CashPaymentStrategy implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Cash: payment successful");
    }
}
