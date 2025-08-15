package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.StrategyPattern;

/**
 * @author 25619
 * @date 2024/11/27 16:57:14
 * @Description:
 */
public class PayPalPayment implements PaymentStrategy{
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.println("使用PayPal支付：" + amount + "，邮箱：" + email);
    }
}
