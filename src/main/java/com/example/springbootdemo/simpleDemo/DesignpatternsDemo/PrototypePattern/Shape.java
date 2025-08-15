package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.PrototypePattern;

/**
 * @author 25619
 * @date 2024/11/27 10:43:15
 * @Description:
 */
abstract class Shape implements Cloneable {
    protected String type;

    public abstract void draw();

    public String getType() {
        return type;
    }

    public Object clone() {
        Object clone = null;
        try {
            clone = super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        return clone;
    }
}

