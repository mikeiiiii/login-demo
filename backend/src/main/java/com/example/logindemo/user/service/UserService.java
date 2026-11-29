package com.example.logindemo.user.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.example.logindemo.user.entity.User;

public interface UserService extends IService<User> {

    /**
     * 登录
     */
    void login(String username, String password);

    /**
     * 注册功能
     *
     * @param username 用户名
     * @param password 密码
     */
    void saveUser(String username, String password);
}
