package org.example.student_management;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = DepartmentValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)

public @interface ValidDepartment{
    String message() default "Invalid department";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default{};
}

