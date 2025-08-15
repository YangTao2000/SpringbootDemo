package com.example.springbootdemo.dao;

import com.example.springbootdemo.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/**
 * @author 25619
 * @date 2024/6/23 12:38:00
 * @Description:
 */

@Mapper
public interface UserMapper {

    List<HashMap<String, Objects>> selectAll(@Param("id") String id);

    void insertUser(@Param("user") User user);
}
