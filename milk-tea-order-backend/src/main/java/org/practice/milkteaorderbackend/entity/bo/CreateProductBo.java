package org.practice.milkteaorderbackend.entity.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

/**
 * @author ljn
 * @Description:
 * @date 2025/4/10/下午3:54
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductBo {
    //分类ID
    @NotBlank(message = "分类ID不能为空")
    private Long categoryId;
    // 商品名称
    @NotBlank(message = "商品名称不能为空")
    private String name;
    // 商品描述
    @NotBlank(message = "商品描述不能为空")
    private String description;
    // 商品价格
    @NotBlank(message = "商品价格不能为空")
    private BigDecimal price;
    // 分类
    @NotBlank(message = "商品分类不能为空")
    private String category;
    // 商品图片URL
    @NotBlank(message = "商品图片URL不能为空")
    private String image;
    // 商品状态（0: 下架, 1: 上架）
    @NotBlank(message = "商品状态不能为空")
    private Boolean status;
}
