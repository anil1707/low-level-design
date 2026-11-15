package org.example.designPatterns.strategyDesignPattern;

import org.example.designPatterns.strategyDesignPattern.strategy.PaymentStrategy;

public class PaymentServiceImpl implements PaymentService{

    PaymentStrategy paymentStrategy;

    public PaymentServiceImpl(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }
    @Override
    public void doPayment(double amount) {
        paymentStrategy.pay(amount);
    }
}
