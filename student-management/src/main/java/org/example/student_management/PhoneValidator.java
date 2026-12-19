package org.example.student_management;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneValidator
        implements ConstraintValidator<ValidPhone,String>{
    public boolean isValid(String phone, ConstraintValidatorContext context){
        if(phone == null)
            return true;
        return phone.matches("[6-9][0-9]{9}");
    }

}
