package com.example.springbootdemo.controller;



import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * @author 25619
 * @date 2025/6/27 10:54:23
 * @Description:
 */


@RestController
public class WebController {

    @GetMapping("/2")
    public void home() {
        try {
            URL url = new URL("http://localhost:8012/onlinePreview?url=aHR0cDovL2xvY2FsaG9zdDo4MDEyL2RlbW8vMTIueGxzeA%3D%3D");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() != 200) {
                throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
            }

            BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));
            String output;
            System.out.println("Output from Server .... \n");
            while ((output = br.readLine()) != null) {
                System.out.println(output);
            }

            conn.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @GetMapping("/")
    @ResponseBody
    public Resource index() throws IOException {
        Resource resource = new ClassPathResource("static/index.jsp"); // 假设你的HTML文件在static/index.html路径下。
        return new FileSystemResource("src/main/resources/static/index.jsp");
    }
}
