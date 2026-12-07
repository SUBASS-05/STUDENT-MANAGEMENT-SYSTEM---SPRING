package org.example.student_management;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String dep;

    public Student(){
    }

    public Student(Integer id,String name,String dep){
        this.id= id;
        this.name= name;
        this.dep = dep;
    }
    public Integer getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getDep(){
        return dep;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setDep(String dep){
        this.dep = dep;
    }
}
