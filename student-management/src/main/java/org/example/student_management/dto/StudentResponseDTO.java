package org.example.student_management.dto;

public class StudentResponseDTO {
    private Integer id;
    private String name;
    private  String dep;
    private String email;
    private  String phone_num;
    private Integer age;


    public StudentResponseDTO(){}

    public StudentResponseDTO(Integer id, String name, String dep, String email, String phone_num,Integer age) {
        this.id = id;
        this.name = name;
        this.dep = dep;
        this.email = email;
        this.phone_num = phone_num;
        this.age = age;
    }

    //getter
    public Integer getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getPhone(){
        return phone_num;
    }
    public String getDep(){
        return dep;
    }
    public Integer getAge(){
        return age;
    }

    //setter
    public void setId(Integer id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setPhone_num(String phone_num){
        this.phone_num = phone_num;
    }
    public void setDep(String dep){
        this.dep = dep;
    }
    public void setAge(Integer age){
        this.age = age;
    }
}


