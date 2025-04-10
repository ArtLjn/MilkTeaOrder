package org.practice.milkteaorderbackend.service;

import org.practice.milkteaorderbackend.entity.Product;
import java.util.List;

/**
 * @author ljn
 * @Description:
 * @date 2025/4/10/下午2:37
 */

public interface ProductService {
    Product getProductById(Long id);
    List<Product> getAllAvailableProducts();
    List<Product> getProductsByCategory(String category);
    Product createProduct(Product product);
    Product updateProduct(Product product);
    void deleteProduct(Long id);
}
