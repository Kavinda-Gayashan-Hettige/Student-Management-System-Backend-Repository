package edu.kavi.service;

import edu.kavi.dto.RequestDto.StudentRequest;
import edu.kavi.entity.Student;

import java.util.List;

public interface StudentService {
    List<StudentRequest> getAllStudents();
    StudentRequest saveStudent(StudentRequest studentDto);

    void deleteStudent(Long id);

    Student updateStudent(Long id, Student studentDetails);
}