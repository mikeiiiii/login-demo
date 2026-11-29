package com.example.logindemo.user.controller;

import com.example.logindemo.user.entity.dto.UserDto;
import com.example.logindemo.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
@Tag(name = "账号认证接口")
public class UserController {

    private final UserService userService;

    @Operation(summary = "登录功能")
    @PostMapping({"/login"})
    public void login(String username, String password) {
        userService.login(username, password);
    }

    @Operation(summary = "新增用户")
    @PostMapping("/add")
    public String saveUser(@RequestBody UserDto dto) {
        userService.saveUser(dto);
        return "注册成功";
    }
}
