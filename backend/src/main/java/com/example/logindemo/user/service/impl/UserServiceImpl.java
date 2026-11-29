package com.example.logindemo.user.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.example.logindemo.user.entity.User;
import com.example.logindemo.user.mapper.UserMapper;
import com.example.logindemo.user.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public void login(String username, String password) {
        if (username == null || password == null) {
            throw new RuntimeException("用户名或密码不能为空");
        }
    }

    @Override
    public void saveUser(String username, String password) {
    }
}
