package org.practice.milkteaorderbackend.service.impl;

import org.practice.milkteaorderbackend.entity.Product;
import org.practice.milkteaorderbackend.entity.bo.CreateProductBo;
import org.practice.milkteaorderbackend.mapper.ProductMapper;
import org.practice.milkteaorderbackend.service.ProductService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductMapper productMapper;

    @Override
    public Product getProductById(Long id) {
        return productMapper.selectById(id);
    }

    @Override
    public List<Product> getAllAvailableProducts() {
        return productMapper.selectAll();
    }

    @Override
    public List<Product> getProductsByCategoryId(Long categoryId) {
        return productMapper.selectByCategoryId(categoryId);
    }


    @Override
    public Product createProduct(CreateProductBo createProductBo) {
        Product product = new Product();
        BeanUtils.copyProperties(createProductBo, product);
        int result = productMapper.insert(product);
        if (result != 1) {
            throw new RuntimeException("Failed to create product");
        }
        return product;
    }


    @Override
    public Product updateProduct(Product product) {
        int result = productMapper.updateById(product);
        if (result != 1) {
            throw new RuntimeException("Failed to update product");
        }
        return product;
    }

    @Override
    public void deleteProduct(Long id) {
        int result = productMapper.deleteById(id);
        if (result != 1) {
            throw new RuntimeException("Failed to delete product");
        }
        productMapper.deleteById(id);
    }

    @Override
    public Product updateProductStatus(Long id, Boolean status) {
        Product product = productMapper.selectById(id);
        product.setStatus(status);
        int result = productMapper.updateById(product);
        if (result != 1) {
            throw new RuntimeException("Failed to update product status");
        }
        return product;
    }

    @Override
    public List<Product> getAllProductsByStatus(Integer status) {
        return productMapper.selectByStatus(status);
    }
}