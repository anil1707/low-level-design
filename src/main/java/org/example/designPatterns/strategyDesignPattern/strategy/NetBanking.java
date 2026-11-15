package org.example.designPatterns.strategyDesignPattern.strategy;

public class NetBanking implements PaymentStrategy{

    @Override
    public void pay(double amount) {
        System.out.println("Net Banking: payment successful");
    }
}
