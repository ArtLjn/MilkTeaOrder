package org.practice.milkteaorderbackend.service.impl;

import org.practice.milkteaorderbackend.entity.Orders;
import org.practice.milkteaorderbackend.entity.OrderItems;
import org.practice.milkteaorderbackend.entity.Product;
import org.practice.milkteaorderbackend.mapper.OrdersMapper;
import org.practice.milkteaorderbackend.service.OrdersService;
import org.practice.milkteaorderbackend.service.OrderItemsService;
import org.practice.milkteaorderbackend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrdersServiceImpl implements OrdersService {

    @Autowired
    private OrdersMapper ordersMapper;

    @Autowired
    private OrderItemsService orderItemsService;

    @Autowired
    private ProductService productService;

    @Override
    @Transactional
    public Long createOrder(Orders orders) {
        // 设置订单创建时间
        orders.setCreateTime(LocalDateTime.now());
        // 设置初始状态为待支付
        orders.setStatus(0);
        // 插入订单
        ordersMapper.insert(orders);
        return orders.getId();
    }

    @Override
    public Orders getOrderById(Long id) {
        Orders order = ordersMapper.selectById(id);
        if (order != null) {
            List<OrderItems> items = orderItemsService.getOrderItemsByOrderId(id);
            // 获取商品图片信息
            enrichOrderItemsWithProductImages(items);
            order.setItems(items);
        }
        return order;
    }

    @Override
    public List<Orders> getOrdersByUserId(Long userId) {
        List<Orders> orders = ordersMapper.selectByUserId(userId);
        // 为每个订单获取订单项
        for (Orders order : orders) {
            List<OrderItems> items = orderItemsService.getOrderItemsByOrderId(order.getId());
            // 获取商品图片信息
            enrichOrderItemsWithProductImages(items);
            order.setItems(items);
        }
        return orders;
    }

    private void enrichOrderItemsWithProductImages(List<OrderItems> items) {
        if (items == null || items.isEmpty()) {
            return;
        }

        // 获取所有商品ID
        List<Long> productIds = items.stream()
                .map(OrderItems::getProductId)
                .distinct()
                .collect(Collectors.toList());

        // 批量获取商品信息
        Map<Long, Product> productMap = productIds.stream()
                .map(productService::getProductById)
                .collect(Collectors.toMap(Product::getId, product -> product));

        // 设置商品图片
        items.forEach(item -> {
            Product product = productMap.get(item.getProductId());
            if (product != null) {
                item.setProductImage(product.getImage());
            }
        });
    }

    @Override
    @Transactional
    public boolean updateOrderStatus(Long id, Integer status) {
        // 检查订单是否存在
        Orders order = ordersMapper.selectById(id);
        if (order == null) {
            return false;
        }
        
        // 更新订单状态
        int result = ordersMapper.updateStatus(id, status);
        return result > 0;
    }

    @Override
    @Transactional
    public boolean cancelOrder(Long id) {
        // 检查订单是否存在
        Orders order = ordersMapper.selectById(id);
        if (order == null) {
            return false;
        }
        
        // 只有待支付的订单可以取消
        if (order.getStatus() != 0) {
            return false;
        }
        
        // 更新订单状态为已取消
        int result = ordersMapper.updateStatus(id, 2);
        return result > 0;
    }

    @Override
    @Transactional
    public boolean payOrder(Long id) {
        // 检查订单是否存在
        Orders order = ordersMapper.selectById(id);
        if (order == null) {
            return false;
        }
        
        // 只有待支付的订单可以支付
        if (order.getStatus() != 0) {
            return false;
        }
        
        // 更新订单状态为已支付
        int result = ordersMapper.updateStatus(id, 1);
        return result > 0;
    }

    @Override
    public List<Orders> getAllOrders(Integer page, Integer size) {
        // 计算偏移量
        int offset = (page - 1) * size;
        // 获取分页订单列表
        List<Orders> orders = ordersMapper.selectAllWithPagination(offset, size);
        // 为每个订单获取订单项
        for (Orders order : orders) {
            List<OrderItems> items = orderItemsService.getOrderItemsByOrderId(order.getId());
            // 获取商品图片信息
            enrichOrderItemsWithProductImages(items);
            order.setItems(items);
        }
        return orders;
    }

    @Override
    public int getTotalOrders() {
        return ordersMapper.countAll();
    }
} 