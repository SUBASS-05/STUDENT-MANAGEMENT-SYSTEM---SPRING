package org.example.student_management;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student addStudent(Student student) {
        if (student.getName() == null || student.getName().isBlank()) {
            throw new RuntimeException("student name is required");
        }
        return studentRepository.save(student);
    }

    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    public Student getStudentById(Integer id){

        return studentRepository.findById(id)
                .orElseThrow(() -> new  StudentNotFoundException("student id not found"));
    }

    public Student updateStudentDep(Integer id, Student updatedStudent){

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->new RuntimeException("student not found"));

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setDep(updatedStudent.getDep());
        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(Integer id){
        if(!studentRepository.existsById(id)){
            throw new RuntimeException("student id not found");
        }
        studentRepository.deleteById(id);
    }
}
