package org.example.designPatterns.strategyDesignPattern;

import org.example.designPatterns.strategyDesignPattern.strategy.PaymentStrategy;

public interface PaymentService {
    public void doPayment(double amount);
}
