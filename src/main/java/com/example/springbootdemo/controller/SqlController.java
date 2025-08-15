package com.example.springbootdemo.controller;

import com.example.springbootdemo.pojo.User;
import com.example.springbootdemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 25619
 * @date 2024/12/5 16:26:34
 * @Description:
 */

@RestController
@CrossOrigin
@RequestMapping("/Sql")
public class SqlController {

    @GetMapping("/query")
    public String queryUser(){
        return "1";
    }
    @Autowired
    UserService userService;

    @GetMapping("/inser")
    public String insertUser(){
        User user=new User(1,"嬴政",000001,"888888", "2024-01-01","13787589651","1613137369",true,"创建者",false,"");
        userService.insertuser(user);
        return "1";
    }


    @GetMapping("/exprotExcel")
    public void exprotExcel(){


    }

}
