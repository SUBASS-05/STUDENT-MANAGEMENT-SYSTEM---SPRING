package org.example.student_management;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private String dep;

    private String email;

    private String phone_num;

    private Integer age;

    public Student() {
    }

    public Student(Integer id, String name, String dep, String email, String phone_num,Integer age) {
        this.id = id;
        this.name = name;
        this.dep = dep;
        this.email = email;
        this.phone_num = phone_num;
        this.age = age;
    }

    //getter

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDep() {
        return dep;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone_num(){
        return phone_num;
    }

    public Integer getAge(){
        return age;
    }

    //setter

    public void setName(String name) {
        this.name = name;
    }

    public void setDep(String dep) {
        this.dep = dep;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone_num(String phone_num){
        this.phone_num = phone_num;
    }

    public void setAge(Integer age){
        this.age = age;
    }

}
