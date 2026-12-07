package org.example.student_management;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping("/getallstudent")
    public List<Student> getAllStudent(){
        return studentService.getAllStudent();
    }

    @PostMapping("/addstudent")
    public Student addStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }

    @GetMapping("/getById/{id}")
    public Student getStudentById(@PathVariable Integer id){
        return studentService.getStudentById(id);
    }

    @PutMapping("/updateDepById/{id}")
    public Student updateStudentDep(@PathVariable Integer id,@RequestBody Student student){
        return studentService.updateStudentDep(id,student);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return "student deleted successfully";
    }
}

