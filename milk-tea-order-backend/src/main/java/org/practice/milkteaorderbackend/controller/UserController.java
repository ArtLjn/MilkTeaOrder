package org.practice.milkteaorderbackend.controller;

import org.practice.milkteaorderbackend.common.Result;
import org.practice.milkteaorderbackend.entity.User;
import org.practice.milkteaorderbackend.entity.bo.RegisterBo;
import org.practice.milkteaorderbackend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        try {
            User user = userService.getUserById(id);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    @PostMapping("/register")
    public Result<Void> register(@RequestBody RegisterBo registerBo) {
        try {
            userService.register(registerBo);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    

    @PostMapping("/login")
    private Result<User> login(@RequestBody RegisterBo registerBo) {
        try {
            User user = userService.login(registerBo.getPhone(), registerBo.getPassword());
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/all")
    public Result<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return Result.success(users);
    }

    @PutMapping("/update")
    public Result<User> updateUser(@RequestBody User user) {
        try {
            userService.updateUser(user);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
} 