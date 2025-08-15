package com.example.springbootdemo.controller;


import com.example.springbootdemo.pojo.User;
import com.example.springbootdemo.service.UserService;
import com.example.springbootdemo.service.aopdemo.Auth;
import com.example.springbootdemo.simpleDemo.excle.ExcelUtil;


import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.FileOutputStream;
import java.io.IOException;

@RestController
@CrossOrigin
@RequestMapping("/user")


public class UserController {

    @Resource
    public UserService userService;


    @PostMapping("/query")
    @Transactional(rollbackFor = Exception.class)
    public String query(@RequestBody User user){

        System.out.println(user);
        try {
            System.out.println(userService.selectAll("1"));
        }catch (Exception e){
            System.out.println("错误");
        }

        return "HELLO";
    }

    @PostMapping("/query2")
    public String query2(){
        return "HELLO";
    }

//    @Autowired
//    CustomStarter customStarter;
//
//    @PostMapping("/query3")
//    public String queryStarter(){
//        CustomStarter customStarter=new CustomStarter("1");
//        customStarter.printMessage();
//        System.out.println("1");
//        return "HELLO";
//    }

//    @Resource
//    yt.example.starterdemo.client.DemoClient demoClient;

    @GetMapping("/aopTest")
    @Auth
    public String aopTest(@RequestParam String name){
        //远程调用
        System.out.println("正在执行接口name" + name);
        System.out.println("执行成功" + name);
        return "Hi,BOy";
    }



    @GetMapping("/excelTest")
    public void excelTest() throws IOException {
        System.out.println( XSSFWorkbook.class.getClassLoader());
        XSSFWorkbook workbook=new XSSFWorkbook();
        ExcelUtil.addWaterMark(workbook);
        FileOutputStream fileOutputStream=new FileOutputStream("qwe.xlsx");
        workbook.write(fileOutputStream);
        fileOutputStream.close();
    }



}
