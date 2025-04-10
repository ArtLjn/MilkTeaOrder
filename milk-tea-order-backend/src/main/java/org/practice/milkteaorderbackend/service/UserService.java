package org.practice.milkteaorderbackend.service;

import org.practice.milkteaorderbackend.entity.User;
import org.practice.milkteaorderbackend.entity.bo.RegisterBo;

import java.util.List;

public interface UserService {
    User getUserById(Long id);
    
    User getUserByPhone(String phone);
    
    void register(RegisterBo registerBo);
    
    void updateUser(User user);
    
    void deleteUser(Long id);

    User login(String phone, String password);

    List<User> getAllUsers();
} 