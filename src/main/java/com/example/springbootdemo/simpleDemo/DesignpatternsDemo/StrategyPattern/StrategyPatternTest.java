package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.StrategyPattern;

/**
 * @author 25619
 * @date 2024/11/27 17:00:11
 * @Description:策略模式是一种行为型设计模式，它定义了一组算法，将每个算法都封装起来，并使它们可以相互替换。
 * 策略模式让算法的变化独立于使用算法的客户端。
 */
public class StrategyPatternTest {
    public static void main(String[] args) {
        ShoppingCart shoppingCart = new ShoppingCart();

        PaymentStrategy creditCardPayment = new CreditCardPayment("1234-5678-9012-3456", "John Doe");
        shoppingCart.setPaymentStrategy(creditCardPayment);
        shoppingCart.checkout(1000);
        // 输出：使用信用卡支付：1000.0，卡号：1234-5678-9012-3456，持卡人：John Doe

        PaymentStrategy payPalPayment = new PayPalPayment("john.doe@example.com");
        shoppingCart.setPaymentStrategy(payPalPayment);
        shoppingCart.checkout(500);
        // 输出：使用PayPal支付：500.0，邮箱：john.doe@example.com
    }
}
