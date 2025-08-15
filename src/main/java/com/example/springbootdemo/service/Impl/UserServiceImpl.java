package com.example.springbootdemo.service.Impl;

import com.example.springbootdemo.pojo.User;
import com.example.springbootdemo.service.UserService;
import com.example.springbootdemo.dao.UserMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/**
 * @author 25619
 * @date 2024/6/23 13:11:35
 * @Description:
 */
@Service
public class UserServiceImpl implements UserService {

    @Resource
    UserMapper userMapper;

    @Override
    public List<HashMap<String, Objects>> selectAll(String id) {
        return userMapper.selectAll(id);
    }

    @Override
    public void insertuser(User user) {
        System.out.println(user);
        userMapper.insertUser(user);
    }
}
