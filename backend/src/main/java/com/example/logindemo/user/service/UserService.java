package com.example.logindemo.user.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.example.logindemo.user.entity.User;
import com.example.logindemo.user.entity.dto.UserDto;

public interface UserService extends IService<User> {

    /**
     * 登录
     */
    void login(String username, String password);

    /**
     * 注册功能
     */
    void saveUser(UserDto dto);
}
