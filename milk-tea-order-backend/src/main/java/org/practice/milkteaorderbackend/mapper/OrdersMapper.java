package org.practice.milkteaorderbackend.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.practice.milkteaorderbackend.entity.Orders;

import java.util.List;

@Mapper
public interface OrdersMapper {
    /**
     * 插入订单
     * @param orders 订单信息
     * @return 影响行数
     */
    int insert(Orders orders);

    /**
     * 根据ID查询订单
     * @param id 订单ID
     * @return 订单信息
     */
    Orders selectById(@Param("id") Long id);

    /**
     * 根据用户ID查询订单列表
     * @param userId 用户ID
     * @return 订单列表
     */
    List<Orders> selectByUserId(@Param("userId") Long userId);

    /**
     * 分页查询所有订单
     * @param offset 偏移量
     * @param limit 每页大小
     * @return 订单列表
     */
    List<Orders> selectAllWithPagination(@Param("offset") int offset, @Param("limit") int limit);

    /**
     * 获取订单总数
     * @return 订单总数
     */
    int countAll();

    /**
     * 更新订单状态
     * @param id 订单ID
     * @param status 订单状态
     * @return 影响行数
     */
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    /**
     * 删除订单
     * @param id 订单ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);
} 