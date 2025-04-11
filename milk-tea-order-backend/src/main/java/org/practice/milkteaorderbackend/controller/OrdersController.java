package org.practice.milkteaorderbackend.controller;

import org.practice.milkteaorderbackend.common.Result;
import org.practice.milkteaorderbackend.entity.Orders;
import org.practice.milkteaorderbackend.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/orders")
public class OrdersController {

    @Autowired
    private OrdersService ordersService;

    /**
     * 创建订单
     */
    @PostMapping
    public Result<Long> createOrder(@RequestBody Orders orders) {
        try {
            Long orderId = ordersService.createOrder(orders);
            return Result.success(orderId);
        } catch (Exception e) {
            return Result.error("创建订单失败");
        }
    }

    /**
     * 获取订单详情
     */
    @GetMapping
    public Result<Orders> getOrderById(@RequestParam Long id) {
        Orders order = ordersService.getOrderById(id);
        if (order != null) {
            return Result.success(order);
        }
        return Result.error("订单不存在");
    }

    /**
     * 获取用户订单列表
     */
    @GetMapping("/user")
    public Result<List<Orders>> getOrdersByUserId(@RequestParam Long userId) {
        List<Orders> orders = ordersService.getOrdersByUserId(userId);
        return Result.success(orders);
    }

    /**
     * 取消订单
     */
    @PutMapping("/cancel")
    public Result<String> cancelOrder(@RequestParam Long id) {
        boolean success = ordersService.cancelOrder(id);
        if (success) {
            return Result.success("取消订单成功");
        }
        return Result.error("取消订单失败");
    }

    /**
     * 支付订单
     */
    @PutMapping("/pay")
    public Result<String> payOrder(@RequestParam Long id) {
        boolean success = ordersService.payOrder(id);
        if (success) {
            return Result.success("支付成功");
        }
        return Result.error("支付失败");
    }

    /**
     * 更新订单状态
     */
    @PutMapping("/status")
    public Result<String> updateOrderStatus(@RequestParam Long id, @RequestParam Integer status) {
        boolean success = ordersService.updateOrderStatus(id, status);
        if (success) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 获取所有订单（分页）
     */
    @GetMapping("/all")
    public Result<Map<String, Object>> getAllOrders(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        List<Orders> orders = ordersService.getAllOrders(page, size);
        int total = ordersService.getTotalOrders();
        Map<String, Object> result = new HashMap<>();
        result.put("list", orders);
        result.put("total", total);
        return Result.success(result);
    }
} 