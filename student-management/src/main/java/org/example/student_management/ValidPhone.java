package org.example.student_management;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PhoneValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)

public @interface ValidPhone {
    String message() default "enter the valid phone number";
    Class<?>[] groups() default{};
    Class<? extends Payload>[] payload() default{};
}
