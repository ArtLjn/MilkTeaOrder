package org.practice.milkteaorderbackend.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ljn
 * @Description:
 * @date 2025/4/10/上午9:50
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    private int id;// 地址ID
    private int user_id;// 用户id
    private String name;// 姓名
    private String phone;// 手机号
    private String province; // 省
    private String city; // 市
    private String district; // 区
    private String detail; // 详细地址

    @JsonProperty("is_default")
    private boolean is_default;    // 是否为默认地址
}
