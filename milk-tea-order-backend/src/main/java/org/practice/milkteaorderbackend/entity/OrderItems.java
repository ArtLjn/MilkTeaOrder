package org.practice.milkteaorderbackend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author ljn
 * @Description: 订单商品明细实体类
 * @date 2025/4/11/下午2:46
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItems {
    /**
     * 明细ID
     */
    private Long id;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 商品ID
     */
    private Long productId;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 商品图片
     */
    private String productImage;

    /**
     * 商品单价
     */
    private BigDecimal price;

    /**
     * 购买数量
     */
    private Integer quantity;

    /**
     * 温度要求：热/常温/少冰
     */
    private String temperature;

    /**
     * 甜度要求：全糖/半糖/无糖
     */
    private String sweetness;

    /**
     * 杯型：中杯
     */
    private String cupSize;
}