package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.BuilderPattern;

import lombok.Data;

/**
 * @author 25619
 * @date 2024/11/27 16:05:36
 * @Description:
 */

@Data
class Pizza {
    private String size;
    private boolean cheese;
    private boolean pepperoni;
    private boolean bacon;

    public Pizza(String size, boolean cheese, boolean pepperoni, boolean bacon) {
        this.size = size;
        this.cheese = cheese;
        this.pepperoni = pepperoni;
        this.bacon = bacon;
    }

    // 省略getter和setter方法
}

