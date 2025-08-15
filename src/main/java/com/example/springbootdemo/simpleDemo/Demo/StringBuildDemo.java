package com.example.springbootdemo.simpleDemo.Demo;


import java.io.UnsupportedEncodingException;

/**
 * @Author: YourName
 * @Date: 2023/12/04 11:37
 * @Description:字符串转HEX码；
 **/

public class StringBuildDemo {
    public static void main(String[] args) {
        String charts = "你好啊";
        try {
            byte[] bytes = charts.getBytes("UTF-8");
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02X", b));
            }
            String chartsHex = sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }

    }

    static {
        System.out.println("2");
    }
}
