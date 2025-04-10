package org.practice.milkteaorderbackend.service;

import org.practice.milkteaorderbackend.entity.Product;
import org.practice.milkteaorderbackend.entity.bo.CreateProductBo;

import java.util.List;

/**
 * @author ljn
 * @Description:
 * @date 2025/4/10/下午2:37
 */

public interface ProductService {
    /**
     * Get product by id
     * @param id product id
     * @return product
     */
    Product getProductById(Long id);

    /**
     * Get all available products
     * @return list of products
     */
    List<Product> getAllAvailableProducts();

    /**
     * Get products by category id
     * @param categoryId category id
     * @return list of products
     */
    List<Product> getProductsByCategoryId(Long categoryId);

    /**
     * Create a new product
     * @param createProductBo product information
     * @return created product
     */
    Product createProduct(CreateProductBo createProductBo);

    /**
     * Update product information
     * @param product product information
     * @return updated product
     */
    Product updateProduct(Product product);

    /**
     * Delete product by id
     * @param id product id
     */
    void deleteProduct(Long id);

    /**
     * Update product status
     * @param id product id
     * @param status new status
     * @return updated product
     */
    Product updateProductStatus(Long id, Boolean status);

    /**
     * Get all products by status
     * @param status status
     * @return list of products
     */
    List<Product> getAllProductsByStatus(Integer status);
}
