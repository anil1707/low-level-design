package org.example.designPatterns.strategyDesignPattern;

import org.example.designPatterns.strategyDesignPattern.strategy.CashPaymentStrategy;

public class Main {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentServiceImpl(new CashPaymentStrategy());

        paymentService.doPayment(3000);
    }
}
