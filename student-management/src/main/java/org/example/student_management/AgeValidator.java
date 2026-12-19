package org.example.student_management;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AgeValidator
        implements ConstraintValidator<ValidAge, Integer> {
    @Override
    public boolean isValid(Integer age, ConstraintValidatorContext Context) {

        if(age == null){
            return true;
        }
        return age >= 18 && age <= 30;
    }
}
