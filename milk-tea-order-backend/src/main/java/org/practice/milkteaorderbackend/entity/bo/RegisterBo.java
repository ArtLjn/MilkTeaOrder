package org.practice.milkteaorderbackend.entity.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.practice.milkteaorderbackend.validation.PasswordMatch;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * @author ljn
 * @Description: 注册输入
 * @date 2025/4/10/上午9:41
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@PasswordMatch
public class RegisterBo {
    @NotBlank(message = "手机号不能为空")
    @Size(max = 11, min = 11, message = "手机号长度必须为11位")
    private String phone;
    @NotBlank(message = "密码不能为空")
    @Size(max = 32, min = 6, message = "密码长度必须为6-32位")
    private String password;
    @NotBlank(message = "确认密码不能为空")
    @Size(max = 32, min = 6, message = "确认密码长度必须为6-32位")
    private String confirmPassword;
}