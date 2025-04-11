package org.practice.milkteaorderbackend.service;

import org.practice.milkteaorderbackend.entity.OrderItems;
import java.util.List;

public interface OrderItemsService {

    /**
     * 批量保存订单商品
     */
    boolean saveOrderItems(List<OrderItems> items);

    /**
     * 根据订单ID获取商品明细
     */
    List<OrderItems> getOrderItemsByOrderId(Long orderId);

    /**
     * 获取单个商品明细
     */
    OrderItems getOrderItemById(Long id);

    /**
     * 更新商品明细
     */
    boolean updateOrderItem(OrderItems item);

    /**
     * 删除商品明细
     */
    boolean deleteOrderItem(Long id);
}