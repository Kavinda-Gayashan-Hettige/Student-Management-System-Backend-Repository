package edu.kavi.service.impl;

import edu.kavi.dto.RequestDto.StudentRequest;
import edu.kavi.entity.Student;
import edu.kavi.repository.StudentRepository;
import edu.kavi.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<StudentRequest> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(this.studentRepository == null ? null : this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public StudentRequest saveStudent(StudentRequest studentDto) {
        Student student = mapToEntity(studentDto);
        Student savedStudent = studentRepository.save(student);
        return mapToDto(savedStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Course not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public Student updateStudent(Long id, Student studentDetails) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));


        existingStudent.setName(studentDetails.getName());
        existingStudent.setEmail(studentDetails.getEmail());
        existingStudent.setCourse(studentDetails.getCourse());


        return studentRepository.save(existingStudent);
    }

    // Helper methods for mapping
    private StudentRequest mapToDto(Student student) {
        StudentRequest dto = new StudentRequest();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setCourse(student.getCourse());
        return dto;
    }

    private Student mapToEntity(StudentRequest dto) {
        Student student = new Student();
        student.setId(dto.getId());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());
        return student;
    }
}
