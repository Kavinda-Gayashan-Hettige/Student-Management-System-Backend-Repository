package edu.kavi.service.impl;

import edu.kavi.dto.StudentDto;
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
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(this.studentRepository == null ? null : this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public StudentDto saveStudent(StudentDto studentDto) {
        Student student = mapToEntity(studentDto);
        Student savedStudent = studentRepository.save(student);
        return mapToDto(savedStudent);
    }

    // Helper methods for mapping
    private StudentDto mapToDto(Student student) {
        StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setCourse(student.getCourse());
        return dto;
    }

    private Student mapToEntity(StudentDto dto) {
        Student student = new Student();
        student.setId(dto.getId());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());
        return student;
    }
}
