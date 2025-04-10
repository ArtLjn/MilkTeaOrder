package org.practice.milkteaorderbackend.controller;

import org.practice.milkteaorderbackend.common.Result;
import org.practice.milkteaorderbackend.entity.ProductSpec;
import org.practice.milkteaorderbackend.service.ProductSpecService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品规格控制器
 */
@RestController
@RequestMapping("/api/product-spec")
public class ProductSpecController {

    @Autowired
    private ProductSpecService productSpecService;

    /**
     * 创建商品规格
     */
    @PostMapping("/create")
    public Result<ProductSpec> createProductSpec(@RequestBody ProductSpec productSpec) {
        ProductSpec createdSpec = productSpecService.createProductSpec(productSpec);
        return Result.success(createdSpec);
    }

    /**
     * 更新商品规格
     */
    @PutMapping("/update")
    public Result<ProductSpec> updateProductSpec(@RequestBody ProductSpec productSpec) {
        ProductSpec updatedSpec = productSpecService.updateProductSpec(productSpec);
        return Result.success(updatedSpec);
    }

    /**
     * 删除商品规格
     */
    @DeleteMapping("/delete")
    public Result<Void> deleteProductSpec(@RequestParam Long id) {
        productSpecService.deleteProductSpec(id);
        return Result.success(null);
    }

    /**
     * 获取商品规格详情
     */
    @GetMapping("/detail")
    public Result<ProductSpec> getProductSpecById(@RequestParam Long id) {
        ProductSpec productSpec = productSpecService.getProductSpecById(id);
        return Result.success(productSpec);
    }

    /**
     * 获取商品的所有规格
     */
    @GetMapping("/list")
    public Result<List<ProductSpec>> getProductSpecsByProductId(@RequestParam Long productId) {
        List<ProductSpec> specs = productSpecService.getProductSpecsByProductId(productId);
        return Result.success(specs);
    }

    /**
     * 获取商品的可用规格
     */
    @GetMapping("/available")
    public Result<List<ProductSpec>> getAvailableProductSpecs(@RequestParam Long productId) {
        List<ProductSpec> specs = productSpecService.getAvailableProductSpecs(productId);
        return Result.success(specs);
    }

    /**
     * 批量创建商品规格
     */
    @PostMapping("/batch-create")
    public Result<List<ProductSpec>> batchCreateProductSpecs(@RequestBody List<ProductSpec> productSpecs) {
        List<ProductSpec> createdSpecs = productSpecService.batchCreateProductSpecs(productSpecs);
        return Result.success(createdSpecs);
    }
} 