package org.practice.milkteaorderbackend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author ljn
 * @Description: 购物车
 * @date 2025/4/11/上午11:39
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cart {
    private Long id;
    private Long userId;
    private Long productId;
    private Long specId;
    private int quantity;
    private String temperature;
    private String sweetness;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    // 关联商品信息
    private Product product;
    
    // 关联规格信息
    private ProductSpec spec;
}
