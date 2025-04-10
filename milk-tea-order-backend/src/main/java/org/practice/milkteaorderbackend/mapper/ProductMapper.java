package org.practice.milkteaorderbackend.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.practice.milkteaorderbackend.entity.Product;

import java.util.List;

@Mapper
public interface ProductMapper {
    /**
     * 插入商品
     * @param product 商品信息
     * @return 影响行数
     */
    int insert(Product product);

    /**
     * 根据ID更新商品
     * @param product 商品信息
     * @return 影响行数
     */
    int updateById(Product product);

    /**
     * 根据ID删除商品
     * @param id 商品ID
     * @return 影响行数
     */
    int deleteById(Long id);

    /**
     * 根据ID查询商品
     * @param id 商品ID
     * @return 商品信息
     */
    Product selectById(Long id);

    /**
     * 查询所有商品
     * @return 商品列表
     */
    List<Product> selectAll();

    /**
     * 根据分类ID查询商品
     * @param categoryId 分类ID
     * @return 商品列表
     */
    List<Product> selectByCategoryId(Long categoryId);

    /**
     * 根据状态查询商品
     * @param status 状态：0-下架，1-上架
     * @return 商品列表
     */
    List<Product> selectByStatus(Integer status);
}