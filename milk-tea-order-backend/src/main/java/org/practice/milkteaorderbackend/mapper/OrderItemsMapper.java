package org.practice.milkteaorderbackend.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.practice.milkteaorderbackend.entity.OrderItems;
import java.util.List;

@Mapper
public interface OrderItemsMapper {

    /**
     * 批量插入订单商品
     */
    int batchInsert(List<OrderItems> items);

    /**
     * 根据订单ID查询商品明细
     */
    List<OrderItems> findByOrderId(Long orderId);

    /**
     * 根据ID查询商品明细
     */
    OrderItems findById(Long id);

    /**
     * 更新商品明细
     */
    int update(OrderItems item);

    /**
     * 删除商品明细
     */
    int deleteById(Long id);
}