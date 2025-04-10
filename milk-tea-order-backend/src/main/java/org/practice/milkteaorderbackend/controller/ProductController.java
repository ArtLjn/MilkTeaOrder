package org.practice.milkteaorderbackend.controller;

import org.practice.milkteaorderbackend.common.Result;
import org.practice.milkteaorderbackend.entity.Product;
import org.practice.milkteaorderbackend.entity.bo.CreateProductBo;
import org.practice.milkteaorderbackend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ljn
 * @Description:
 * @date 2025/4/10/下午2:36
 */

@RestController
@RequestMapping("/api/product")
public class ProductController {
    @Autowired
    ProductService productService;

    @PostMapping("/createProduct")
    public Result<Product> createProduct(@RequestBody CreateProductBo createProductBo) {
        Product createdProduct = productService.createProduct(createProductBo);
        return Result.success(createdProduct);
    }

    @GetMapping("/getProductByCategoryId")
    public Result<Product> getProductByCategoryId(@RequestParam Long categoryId) {
        List<Product> product = productService.getProductsByCategoryId(categoryId);
        return Result.success(null,product);
    }

    @GetMapping("/getAllProduct")
    public Result<Product> getAllProduct() {
        List<Product> product = productService.getAllAvailableProducts();
        return Result.success(null,product);
    }

    @PutMapping("/updateProductStatus")
    public Result<Product> updateProductStatus(@RequestParam Long id, @RequestParam Boolean status) {
        Product updatedProduct = productService.updateProductStatus(id, status);
        return Result.success(updatedProduct);
    }

    @PutMapping("/updateProduct")
    public Result<Product> updateProduct(@RequestBody Product product) {
        Product updatedProduct = productService.updateProduct(product);
        return Result.success(updatedProduct);
    }

    @DeleteMapping("/deleteProduct")
    public Result<Void> deleteProduct(@RequestParam Long id) {
        productService.deleteProduct(id);
        return Result.success(null);
    }

    @GetMapping("/getAllProductsByStatus")
    public Result<Product> getAllProductsByStatus(@RequestParam Integer status) {
        List<Product> products = productService.getAllProductsByStatus(status);
        return Result.success(null,products);
    }

    @GetMapping("/getProductById")
    public Result<Product> getProductById(@RequestParam Long id) {
        Product product = productService.getProductById(id);
        return Result.success(product);
    }
}
