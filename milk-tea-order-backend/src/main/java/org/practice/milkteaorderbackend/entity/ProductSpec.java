package org.practice.milkteaorderbackend.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author ljn
 * @Description: 商品规格
 * @date 2025/4/10/下午6:39
 */

@Data
public class ProductSpec {
    private Long id;
    private Long productId;
    private String name;
    private BigDecimal price;
    private Boolean status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
