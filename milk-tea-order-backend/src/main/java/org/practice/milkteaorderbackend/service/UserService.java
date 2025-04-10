package org.practice.milkteaorderbackend.service;

import org.practice.milkteaorderbackend.entity.User;
import org.practice.milkteaorderbackend.entity.bo.RegisterBo;

public interface UserService {
    User getUserById(Long id);
    
    User getUserByPhone(String phone);
    
    void register(RegisterBo registerBo);
    
    void updateUser(User user);
    
    void deleteUser(Long id);

    User login(String phone, String password);
} 