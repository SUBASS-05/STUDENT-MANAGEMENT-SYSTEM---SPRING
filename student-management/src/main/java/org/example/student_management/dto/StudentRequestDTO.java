package org.example.student_management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.example.student_management.ValidAge;
import org.example.student_management.ValidDepartment;
import org.example.student_management.ValidPhone;

public class StudentRequestDTO {

    @NotBlank(message = "Student name is required")
    @Size(min = 3, max = 30, message = "name must contain 3to 30 character")
    private String name;

    @NotBlank(message = "Student department is required")
    @ValidDepartment
    private String dep;

    @NotBlank(message = "email id required")
    @Email(message = "email should be in correct format")
    private String email;

    @NotBlank(message = "phone number is required")
    @ValidPhone
    private String phone_num;

    @NotNull(message = "age should not be null")
    @ValidAge
    private Integer age;

    public StudentRequestDTO() {
    }

    public StudentRequestDTO(String name, String dep, String email, String phone_num, Integer age) {
        this.name = name;
        this.dep = dep;
        this.email = email;
        this.phone_num = phone_num;
        this.age = age;
    }

    //getter

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone_num() {
        return phone_num;
    }

    public String getDep() {
        return dep;
    }

    public Integer getAge() {
        return age;
    }

    //setter

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone_num) {
        this.phone_num = phone_num;
    }

    public void setDep(String dep) {
        this.dep = dep;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
