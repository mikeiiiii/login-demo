package com.example.logindemo.user.entity.dto;

import lombok.Data;

@Data
public class UserDto {

    /**
     * 账号
     */
    private String account;

    /**
     * 密码
     */
    private String password;
}
