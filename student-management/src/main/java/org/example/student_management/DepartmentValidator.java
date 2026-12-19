package org.example.student_management;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class DepartmentValidator
        implements ConstraintValidator<ValidDepartment, String> {

    private final List<String> departments = List.of("CSE","IT","ECE","MECH");

    @Override
    public boolean isValid(
            String department, ConstraintValidatorContext context){
        if(department == null){
            return true;
        }
        return departments.contains(department.trim().toUpperCase());
    }
}
