package org.practice.milkteaorderbackend.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.practice.milkteaorderbackend.entity.Cart;

import java.util.List;

@Mapper
public interface CartMapper {
    int insert(Cart cart);
    int update(Cart cart);
    int deleteById(Long id);
    Cart selectById(Long id);
    List<Cart> selectByUserId(Long userId);
    Cart selectByUserAndProduct(Long userId, Long productId, Long specId);
} 