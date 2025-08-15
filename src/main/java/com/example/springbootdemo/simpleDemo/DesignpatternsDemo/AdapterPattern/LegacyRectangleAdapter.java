package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.AdapterPattern;

/**
 * @author 25619
 * @date 2024/11/27 16:25:35
 * @Description:
 */
class LegacyRectangleAdapter implements Rectangle {
    private LegacyRectangle legacyRectangle;

    public LegacyRectangleAdapter(LegacyRectangle legacyRectangle) {
        this.legacyRectangle = legacyRectangle;
    }

    @Override
    public double getArea() {
        return legacyRectangle.calculateArea();
    }
}