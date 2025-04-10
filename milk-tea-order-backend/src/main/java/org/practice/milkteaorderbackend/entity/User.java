package org.practice.milkteaorderbackend.entity;

import lombok.Data;


@Data
public class User {
    private int id;
    private String phone;
    private String password;
    private String nickname;
    private String avatar;
    private int gender;
} 