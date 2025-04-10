package org.practice.milkteaorderbackend.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.practice.milkteaorderbackend.entity.ProductSpec;

import java.util.List;

@Mapper
public interface ProductSpecMapper {
    /**
     * 插入商品规格
     * @param productSpec 商品规格信息
     * @return 影响行数
     */
    int insert(ProductSpec productSpec);

    /**
     * 根据ID更新商品规格
     * @param productSpec 商品规格信息
     * @return 影响行数
     */
    int updateById(ProductSpec productSpec);

    /**
     * 根据ID删除商品规格
     * @param id 规格ID
     * @return 影响行数
     */
    int deleteById(Long id);

    /**
     * 根据ID查询商品规格
     * @param id 规格ID
     * @return 商品规格信息
     */
    ProductSpec selectById(Long id);

    /**
     * 根据商品ID查询所有规格
     * @param productId 商品ID
     * @return 商品规格列表
     */
    List<ProductSpec> selectByProductId(Long productId);

    /**
     * 根据商品ID和状态查询规格
     * @param productId 商品ID
     * @param status 状态
     * @return 商品规格列表
     */
    List<ProductSpec> selectByProductIdAndStatus(Long productId, Boolean status);
} 