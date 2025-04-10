package org.practice.milkteaorderbackend.service.impl;

import org.practice.milkteaorderbackend.entity.User;
import org.practice.milkteaorderbackend.entity.bo.RegisterBo;
import org.practice.milkteaorderbackend.mapper.UserMapper;
import org.practice.milkteaorderbackend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }
    
    @Override
    public User getUserByPhone(String phone) {
        return userMapper.selectByPhone(phone);
    }
    
    @Override
    public void register(RegisterBo registerBo) {
        // Check if phone number already exists
        User existingUser = userMapper.selectByPhone(registerBo.getPhone());
        if (existingUser != null) {
            throw new RuntimeException("Phone number already registered");
        }
        User user = new User();
        user.setPhone(registerBo.getPhone());
        user.setPassword(registerBo.getPassword());
        user.setNickname("神秘用户");
        user.setAvatar("https://ui-avatars.com/api/?name="+user.getPhone());
        user.setGender(0);
        int result = userMapper.insert(user);
        if (result != 1) {
            throw new RuntimeException("Failed to register user");
        }
    }


    
    @Override
    public void updateUser(User user) {
//        User existingUser = userMapper.selectById(user.getId());
//        if (existingUser == null) {
//            throw new RuntimeException("User not found");
//        }
//
//        // If password is being updated, encrypt it
//        if (user.getPassword() != null && !user.getPassword().equals(existingUser.getPassword())) {
//            user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
//        }
//
//        userMapper.update(user);
    }

    @Override
    public void deleteUser(Long id) {
//        User existingUser = userMapper.selectById(id);
//        if (existingUser == null) {
//            throw new RuntimeException("User not found");
//        }
//
//        userMapper.deleteById(id);
    }

    @Override
    public User login(String phone, String password) {
        User user = userMapper.selectByPhone(phone);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    @Override
    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }
} 