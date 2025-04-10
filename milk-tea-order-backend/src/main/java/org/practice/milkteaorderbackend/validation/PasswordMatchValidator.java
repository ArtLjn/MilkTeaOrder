package org.practice.milkteaorderbackend.validation;

import org.practice.milkteaorderbackend.entity.User;
import org.practice.milkteaorderbackend.entity.bo.RegisterBo;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, RegisterBo> {
    @Override
    public void initialize(PasswordMatch constraintAnnotation) {
    }

    @Override
    public boolean isValid(RegisterBo registerBo, ConstraintValidatorContext context) {
        if (registerBo == null || registerBo.getPassword() == null || registerBo.getConfirmPassword() == null) {
            return true; // Let @NotNull handle null validation
        }
        return registerBo.getPassword().equals(registerBo.getConfirmPassword());
    }
} 