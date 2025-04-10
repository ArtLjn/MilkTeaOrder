package org.practice.milkteaorderbackend.service;

import org.practice.milkteaorderbackend.entity.ProductSpec;

import java.util.List;

/**
 * 商品规格服务接口
 */
public interface ProductSpecService {
    /**
     * 创建商品规格
     * @param productSpec 商品规格信息
     * @return 创建的商品规格
     */
    ProductSpec createProductSpec(ProductSpec productSpec);

    /**
     * 更新商品规格
     * @param productSpec 商品规格信息
     * @return 更新后的商品规格
     */
    ProductSpec updateProductSpec(ProductSpec productSpec);

    /**
     * 删除商品规格
     * @param id 规格ID
     */
    void deleteProductSpec(Long id);

    /**
     * 获取商品规格详情
     * @param id 规格ID
     * @return 商品规格信息
     */
    ProductSpec getProductSpecById(Long id);

    /**
     * 获取商品的所有规格
     * @param productId 商品ID
     * @return 商品规格列表
     */
    List<ProductSpec> getProductSpecsByProductId(Long productId);

    /**
     * 获取商品的可用规格
     * @param productId 商品ID
     * @return 商品规格列表
     */
    List<ProductSpec> getAvailableProductSpecs(Long productId);

    /**
     * 批量创建商品规格
     * @param productSpecs 商品规格列表
     * @return 创建的商品规格列表
     */
    List<ProductSpec> batchCreateProductSpecs(List<ProductSpec> productSpecs);
} 