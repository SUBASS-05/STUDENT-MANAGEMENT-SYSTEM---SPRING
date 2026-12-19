package org.example.student_management;

import jakarta.validation.Valid;
import org.example.student_management.dto.StudentRequestDTO;
import org.example.student_management.dto.StudentResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping("/getallstudent")
    public List<StudentResponseDTO> getAllStudent(){
        return studentService.getAllStudent();
    }

    @PostMapping("/addstudent")
    public StudentResponseDTO addStudent(
            @Valid @RequestBody StudentRequestDTO requestDTO) {
        return studentService.addStudent(requestDTO);
    }

    @GetMapping("/getById/{id}")
    public StudentResponseDTO getStudentById(
            @PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    @PutMapping("/updatestudent/{id}")
    public StudentResponseDTO updateStudent(
            @PathVariable Integer id,
            @Valid @RequestBody StudentRequestDTO requestDTO) {
        return studentService.updateStudent(id,requestDTO);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable Integer id){
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }

    //  local exception handling

}

