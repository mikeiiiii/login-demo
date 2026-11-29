package com.example.logindemo.user.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.example.logindemo.user.entity.User;
import com.example.logindemo.user.entity.dto.UserDto;
import com.example.logindemo.user.mapper.UserMapper;
import com.example.logindemo.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final PasswordEncoder passwordEncoder;

    @Override
    public void login(String username, String password) {
        if (username == null || password == null) {
            throw new RuntimeException("用户名或密码不能为空");
        }
    }

    @Override
    public void saveUser(UserDto dto) {
        if (dto.getAccount() == null || dto.getPassword() == null) {
            throw new RuntimeException("用户名或密码不能为空");
        }
        User user = new User();
        user.setAccount(dto.getAccount());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        if (!save(user)) {
            throw new IllegalStateException("注册失败");
        }
    }
}
