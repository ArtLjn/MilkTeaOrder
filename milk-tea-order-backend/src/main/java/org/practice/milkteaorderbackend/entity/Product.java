package org.practice.milkteaorderbackend.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author ljn
 * @Description:
 * @date 2025/4/10/下午2:34
 */

@Data
public class Product {
    // 商品ID
    private Long id;
    // 分类ID
    private Long categoryId;
    // 商品名称
    private String name;
    // 商品描述
    private String description;
    // 商品价格
    private BigDecimal price;
    // 商品图片URL
    private String image;
    // 商品状态（0: 下架, 1: 上架）
    private Boolean status;
    // 创建时间
    private LocalDateTime createTime;
    // 更新时间
    private LocalDateTime updateTime;
}