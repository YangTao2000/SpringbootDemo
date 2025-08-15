package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.StrategyPattern;

/**
 * @author 25619
 * @date 2024/11/27 16:59:48
 * @Description:
 */
public class ShoppingCart {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(double amount) {
        paymentStrategy.pay(amount);
    }
}
