package org.practice.milkteaorderbackend.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.practice.milkteaorderbackend.entity.OrderItems;
import org.practice.milkteaorderbackend.mapper.OrderItemsMapper;
import org.practice.milkteaorderbackend.service.OrderItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;

@Slf4j
@Service
public class OrderItemsServiceImpl implements OrderItemsService {

    @Autowired
    private OrderItemsMapper orderItemsMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveOrderItems(List<OrderItems> items) {
        if (CollectionUtils.isEmpty(items)) {
            log.warn("订单商品列表为空");
            return false;
        }

        try {
            // 批量插入订单商品
            int rows = orderItemsMapper.batchInsert(items);
            return rows == items.size();
        } catch (Exception e) {
            log.error("保存订单商品失败", e);
            throw new RuntimeException("保存订单商品失败", e);
        }
    }

    @Override
    public List<OrderItems> getOrderItemsByOrderId(Long orderId) {
        if (orderId == null) {
            log.warn("订单ID为空");
            return null;
        }

        try {
            return orderItemsMapper.findByOrderId(orderId);
        } catch (Exception e) {
            log.error("查询订单商品失败, orderId: {}", orderId, e);
            return null;
        }
    }

    @Override
    public OrderItems getOrderItemById(Long id) {
        if (id == null) {
            log.warn("商品明细ID为空");
            return null;
        }

        try {
            return orderItemsMapper.findById(id);
        } catch (Exception e) {
            log.error("查询商品明细失败, id: {}", id, e);
            return null;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateOrderItem(OrderItems item) {
        if (item == null || item.getId() == null) {
            log.warn("商品明细或ID为空");
            return false;
        }

        try {
            // 检查商品明细是否存在
            OrderItems existingItem = orderItemsMapper.findById(item.getId());
            if (existingItem == null) {
                log.warn("商品明细不存在, id: {}", item.getId());
                return false;
            }

            // 更新商品明细
            int rows = orderItemsMapper.update(item);
            return rows > 0;
        } catch (Exception e) {
            log.error("更新商品明细失败, id: {}", item.getId(), e);
            throw new RuntimeException("更新商品明细失败", e);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteOrderItem(Long id) {
        if (id == null) {
            log.warn("商品明细ID为空");
            return false;
        }

        try {
            // 检查商品明细是否存在
            OrderItems existingItem = orderItemsMapper.findById(id);
            if (existingItem == null) {
                log.warn("商品明细不存在, id: {}", id);
                return false;
            }

            // 删除商品明细
            int rows = orderItemsMapper.deleteById(id);
            return rows > 0;
        } catch (Exception e) {
            log.error("删除商品明细失败, id: {}", id, e);
            throw new RuntimeException("删除商品明细失败", e);
        }
    }
}