package com.example.logindemo.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@TableName("users")
public class User {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private String nickname;

    @TableField("avatar_url")
    private String avatarUrl;

    private String account;

    @ToString.Exclude
    private String password;

    private String role;
    private String phone;
    private String email;
    private String del;

    @TableField("updated_time")
    private LocalDateTime updatedTime;

    @TableField("created_time")
    private LocalDateTime createdTime;
}
