package com.example.springbootdemo.simpleDemo.DesignpatternsDemo.PrototypePattern;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 25619
 * @date 2024/12/6 16:40:36
 * @Description: 绘制三角形
 */

@Slf4j
public class Triangle extends Shape{
    @Override
    public void draw() {
        log.info("绘制三角形");
    }
}
