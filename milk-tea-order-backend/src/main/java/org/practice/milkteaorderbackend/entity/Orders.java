package org.practice.milkteaorderbackend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author ljn
 * @Description:
 * @date 2025/4/11/下午3:10
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Orders {
    private Long id; // 订单ID
    private Long userId; // 用户ID
    private String userName; // 收货人姓名
    private String userPhone; // 收货人电话
    private String address; // 收货地址
    private BigDecimal totalAmount; // 订单总金额
    private Integer status; // 订单状态：0-待支付 1-已支付 2-已取消
    private String remark; // 订单备注
    private LocalDateTime createTime; // 创建时间
    private List<OrderItems> items; // 订单项列表
}
