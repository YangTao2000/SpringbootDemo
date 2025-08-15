package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.StrategyPattern;

/**
 * @author 25619
 * @date 2024/11/27 16:55:05
 * @Description:
 */
public class CreditCardPayment implements PaymentStrategy{
    private String cardNumber;
    private String name;

    public CreditCardPayment(String cardNumber, String name) {
        this.cardNumber = cardNumber;
        this.name = name;
    }

    @Override
    public void pay(double amount) {
        System.out.println("使用信用卡支付：" + amount + "，卡号：" + cardNumber + "，持卡人：" + name);
    }
}
