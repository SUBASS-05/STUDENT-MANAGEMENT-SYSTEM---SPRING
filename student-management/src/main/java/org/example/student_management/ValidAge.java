package org.example.student_management;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = AgeValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)

public @interface ValidAge {
    String message() default "enter the valid age";
    Class<?> [] groups() default{};
    Class<? extends Payload>[] payload() default {};
}
