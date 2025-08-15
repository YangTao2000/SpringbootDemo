package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.AdapterPattern;

/**
 * @author 25619
 * @date 2024/11/27 16:26:59
 * @Description:适配器模式是一种结构型设计模式，它允许不兼容的接口之间进行协同工作。
 * 适配器模式通过创建适配器类来转换一个接口为客户端所期望的另一个接口。
 * 接口转换
 */
public class AdapterPatternTest {
    public static void main(String[] args) {
        LegacyRectangle legacyRectangle = new LegacyRectangle();
        Rectangle rectangleAdapter = new LegacyRectangleAdapter(legacyRectangle);
        double area = rectangleAdapter.getArea();
        System.out.println("矩形的面积：" + area);
    }
}
