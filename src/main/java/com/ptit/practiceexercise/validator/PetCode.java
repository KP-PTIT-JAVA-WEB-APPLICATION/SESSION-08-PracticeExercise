package com.ptit.practiceexercise.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PetCodeValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface PetCode {
    String message() default "Mã phải bắt đầu bằng PET_";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}