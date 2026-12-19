package org.example.student_management;

import org.example.student_management.dto.StudentRequestDTO;
import org.example.student_management.dto.StudentResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public Student ConvertToEntity(StudentRequestDTO requestDTO){
        Student student = new Student();
        student.setName(requestDTO.getName());
        student.setEmail(requestDTO.getEmail());
        student.setPhone_num(requestDTO.getPhone_num());
        student.setDep(requestDTO.getDep());
        student.setAge(requestDTO.getAge());
        return student;
    }

    private StudentResponseDTO ConvertToResponseDTO(Student student){
        return new StudentResponseDTO(
                student.getId(),
                student.getName(),
                student.getDep(),
                student.getEmail(),
                student.getPhone_num(),
                student.getAge()

        );
    }
    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public StudentResponseDTO addStudent(StudentRequestDTO requestDTO) {

        Student student = ConvertToEntity(requestDTO);
        if (student.getName() == null || student.getName().isBlank()) {
            throw new RuntimeException("student name is required");
        }
        Student savedStudent = studentRepository.save(student);
        return ConvertToResponseDTO(savedStudent);
    }

    public List<StudentResponseDTO> getAllStudent(){
        List<Student> students = studentRepository.findAll();
        return students.stream()
                .map(this::ConvertToResponseDTO)
                .toList();
    }

    public StudentResponseDTO getStudentById(Integer id){

        Student foundedstudent = studentRepository.findById(id)
                .orElseThrow(() -> new  StudentNotFoundException("student id not found"));
        return ConvertToResponseDTO(foundedstudent);
    }

    public StudentResponseDTO updateStudent(Integer id, StudentRequestDTO requestDTO){

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->new RuntimeException("student not found"));

        existingStudent.setName(requestDTO.getName());
        existingStudent.setDep(requestDTO.getDep());
        existingStudent.setEmail(requestDTO.getEmail());
        existingStudent.setPhone_num(requestDTO.getPhone_num());
        existingStudent.setAge(requestDTO.getAge());

        Student updatedStudent = studentRepository.save(existingStudent);

        return ConvertToResponseDTO(updatedStudent);
    }

    public void deleteStudent(Integer id){
        if(!studentRepository.existsById(id)){
            throw new RuntimeException("student id not found");
        }
        studentRepository.deleteById(id);
    }
}
