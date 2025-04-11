package org.practice.milkteaorderbackend.service.impl;

import org.practice.milkteaorderbackend.entity.Cart;
import org.practice.milkteaorderbackend.mapper.CartMapper;
import org.practice.milkteaorderbackend.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartMapper cartMapper;

    @Override
    @Transactional
    public boolean addToCart(Cart cart) {
        // 检查是否已存在相同商品
        Cart existingCart = cartMapper.selectByUserAndProduct(
            cart.getUserId(), 
            cart.getProductId(), 
            cart.getSpecId(),
            cart.getTemperature(),
            cart.getSweetness()
        );

        if (existingCart != null) {
            // 如果已存在，更新数量
            existingCart.setQuantity(existingCart.getQuantity() + cart.getQuantity());
            return cartMapper.update(existingCart) > 0;
        } else {
            // 如果不存在，新增记录
            return cartMapper.insert(cart) > 0;
        }
    }

    @Override
    @Transactional
    public boolean updateCart(Cart cart) {
        // 检查购物车项是否存在
        Cart existingCart = cartMapper.selectById(cart.getId());
        if (existingCart == null) {
            return false;
        }

        // 只更新非空字段
        if (cart.getUserId() != null) {
            existingCart.setUserId(cart.getUserId());
        }
        if (cart.getProductId() != null) {
            existingCart.setProductId(cart.getProductId());
        }
        if (cart.getSpecId() != null) {
            existingCart.setSpecId(cart.getSpecId());
        }
        if (cart.getQuantity() != 0) {
            existingCart.setQuantity(cart.getQuantity());
        }
        if (cart.getCreateTime() != null) {
            existingCart.setCreateTime(cart.getCreateTime());
        }
        if (cart.getUpdateTime() != null) {
            existingCart.setUpdateTime(cart.getUpdateTime());
        }
        if (cart.getTemperature() != null) {
            existingCart.setTemperature(cart.getTemperature());
        }
        if (cart.getSweetness() != null) {
            existingCart.setSweetness(cart.getSweetness());
        }

        return cartMapper.update(existingCart) > 0;
    }

    @Override
    @Transactional
    public boolean deleteFromCart(Long id) {
        return cartMapper.deleteById(id) > 0;
    }

    @Override
    public Cart getCartDetail(Long id) {
        return cartMapper.selectById(id);
    }

    @Override
    public List<Cart> getUserCartList(Long userId) {
        return cartMapper.selectByUserId(userId);
    }

    @Override
    @Transactional
    public boolean clearUserCart(Long userId) {
        List<Cart> cartList = cartMapper.selectByUserId(userId);
        for (Cart cart : cartList) {
            cartMapper.deleteById(cart.getId());
        }
        return true;
    }
} 