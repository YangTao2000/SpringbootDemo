package com.example.springbootdemo.simpleDemo.SimpleWebCrawlerDemo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;

public class SimpleWebCrawler {
    public static void main(String[] args) {
        try {
            // 创建URL对象
            URL url = new URL("https://example.com");

            // 打开连接并创建输入流
            BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));

            String line;
            StringBuilder content = new StringBuilder();

            // 逐行读取网页内容并保存到StringBuilder中
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }

            // 关闭输入流
            reader.close();

            // 打印网页内容
            System.out.println(content.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
