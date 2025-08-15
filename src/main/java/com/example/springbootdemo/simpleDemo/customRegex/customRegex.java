package com.example.springbootdemo.simpleDemo.customRegex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author 25619
 * @date 2025/3/3 17:33:45
 * @Description:正则表达
 */
public class customRegex {
    public static void main(String[] args) {
        String content = "hello 1edu jack tom hello smith hello fff";
        String reg = "\\d";
        Pattern pattern = Pattern.compile(reg);
        Matcher matcher = pattern.matcher(content);

        StringBuffer buffer = new StringBuffer();
        while (matcher.find()) {
            System.out.println("=============");
            content= matcher.group();
        }
        System.out.println(content.replace("\\d","2"));
        System.out.println(content);

        System.out.println(buffer.toString());

    }
}
