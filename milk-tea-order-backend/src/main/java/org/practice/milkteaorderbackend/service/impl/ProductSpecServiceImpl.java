package org.practice.milkteaorderbackend.service.impl;

import org.practice.milkteaorderbackend.entity.ProductSpec;
import org.practice.milkteaorderbackend.mapper.ProductSpecMapper;
import org.practice.milkteaorderbackend.service.ProductSpecService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 商品规格服务实现类
 */
@Service
public class ProductSpecServiceImpl implements ProductSpecService {

    @Autowired
    private ProductSpecMapper productSpecMapper;

    @Override
    @Transactional
    public ProductSpec createProductSpec(ProductSpec productSpec) {
        // 设置默认状态为启用
        if (productSpec.getStatus() == null) {
            productSpec.setStatus(true);
        }
        productSpecMapper.insert(productSpec);
        return productSpec;
    }

    @Override
    @Transactional
    public ProductSpec updateProductSpec(ProductSpec productSpec) {
        // 检查规格是否存在
        ProductSpec existingSpec = productSpecMapper.selectById(productSpec.getId());
        if (existingSpec == null) {
            throw new RuntimeException("商品规格不存在");
        }
        productSpecMapper.updateById(productSpec);
        return productSpec;
    }

    @Override
    @Transactional
    public void deleteProductSpec(Long id) {
        // 检查规格是否存在
        ProductSpec existingSpec = productSpecMapper.selectById(id);
        if (existingSpec == null) {
            throw new RuntimeException("商品规格不存在");
        }
        productSpecMapper.deleteById(id);
    }

    @Override
    public ProductSpec getProductSpecById(Long id) {
        return productSpecMapper.selectById(id);
    }

    @Override
    public List<ProductSpec> getProductSpecsByProductId(Long productId) {
        return productSpecMapper.selectByProductId(productId);
    }

    @Override
    public List<ProductSpec> getAvailableProductSpecs(Long productId) {
        return productSpecMapper.selectByProductIdAndStatus(productId, true);
    }

    @Override
    @Transactional
    public List<ProductSpec> batchCreateProductSpecs(List<ProductSpec> productSpecs) {
        for (ProductSpec spec : productSpecs) {
            // 设置默认状态为启用
            if (spec.getStatus() == null) {
                spec.setStatus(true);
            }
            productSpecMapper.insert(spec);
        }
        return productSpecs;
    }
} 