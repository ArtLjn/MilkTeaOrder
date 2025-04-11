package org.practice.milkteaorderbackend.service;

import org.practice.milkteaorderbackend.entity.Orders;

import java.util.List;

public interface OrdersService {
    /**
     * 创建订单
     * @param orders 订单信息
     * @return 订单ID
     */
    Long createOrder(Orders orders);

    /**
     * 获取订单详情
     * @param id 订单ID
     * @return 订单信息
     */
    Orders getOrderById(Long id);

    /**
     * 获取用户订单列表
     * @param userId 用户ID
     * @return 订单列表
     */
    List<Orders> getOrdersByUserId(Long userId);

    /**
     * 更新订单状态
     * @param id 订单ID
     * @param status 订单状态
     * @return 是否成功
     */
    boolean updateOrderStatus(Long id, Integer status);

    /**
     * 取消订单
     * @param id 订单ID
     * @return 是否成功
     */
    boolean cancelOrder(Long id);

    /**
     * 支付订单
     * @param id 订单ID
     * @return 是否成功
     */
    boolean payOrder(Long id);
} 