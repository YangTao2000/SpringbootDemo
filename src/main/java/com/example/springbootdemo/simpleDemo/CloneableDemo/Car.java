package com.example.springbootdemo.simpleDemo.CloneableDemo;

/**
 * @author 25619
 * @date 2024/11/27 14:31:16
 * @Description:
 */


public class Car implements Cloneable {
    private String sign;
    private int price;


    public Car() {
    }

    public Car(String sign, int price) {
        this.sign = sign;
        this.price = price;
    }


    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }


    @Override
    public String toString() {
        return "Car{" +
                "sign='" + sign + '\'' +
                ", price=" + price +
                '}';
    }

    @Override
    public Car clone(){
        Car car=null;
        try {
            car=(Car) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
        return car;
    }

}