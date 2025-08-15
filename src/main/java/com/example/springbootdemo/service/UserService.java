package com.example.springbootdemo.service;

import com.example.springbootdemo.pojo.User;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/**
 * @author 25619
 * @date 2024/6/23 13:11:35
 * @Description:
 */
public interface UserService {

    List<HashMap<String, Objects>> selectAll(String id);

    void insertuser(User user);
}
