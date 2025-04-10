package org.practice.milkteaorderbackend.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.practice.milkteaorderbackend.entity.User;

import java.util.List;

@Mapper
public interface UserMapper {
    User selectById(@Param("id") Long id);
    
    User selectByPhone(@Param("phone") String phone);
    
    int insert(User user);
    
    int update(User user);
    
    int deleteById(@Param("id") Long id);

    List<User> selectAll();
} 