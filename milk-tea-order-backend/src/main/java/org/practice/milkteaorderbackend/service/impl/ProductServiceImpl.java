package org.practice.milkteaorderbackend.service.impl;

import org.practice.milkteaorderbackend.entity.Product;
import org.practice.milkteaorderbackend.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {


    @Override
    public Product getProductById(Long id) {
        return null;
    }

    @Override
    public List<Product> getAllAvailableProducts() {
        return Collections.emptyList();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return Collections.emptyList();
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }

    @Override
    public Product updateProduct(Product product) {
        return null;
    }

    @Override
    public void deleteProduct(Long id) {

    }
}