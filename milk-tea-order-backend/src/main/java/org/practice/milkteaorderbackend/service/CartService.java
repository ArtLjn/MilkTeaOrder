package org.practice.milkteaorderbackend.service;

import org.practice.milkteaorderbackend.entity.Cart;

import java.util.List;

public interface CartService {
    /**
     * 添加商品到购物车
     * @param cart 购物车信息
     * @return 添加结果
     */
    boolean addToCart(Cart cart);

    /**
     * 更新购物车商品数量
     * @param cart 购物车信息
     * @return 更新结果
     */
    boolean updateCart(Cart cart);

    /**
     * 从购物车删除商品
     * @param id 购物车ID
     * @return 删除结果
     */
    boolean deleteFromCart(Long id);

    /**
     * 获取购物车详情
     * @param id 购物车ID
     * @return 购物车信息
     */
    Cart getCartDetail(Long id);

    /**
     * 获取用户购物车列表
     * @param userId 用户ID
     * @return 购物车列表
     */
    List<Cart> getUserCartList(Long userId);

    /**
     * 清空用户购物车
     * @param userId 用户ID
     * @return 清空结果
     */
    boolean clearUserCart(Long userId);
} 