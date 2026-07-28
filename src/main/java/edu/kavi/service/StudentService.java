package edu.kavi.service;

import edu.kavi.dto.StudentDto;
import java.util.List;

public interface StudentService {
    List<StudentDto> getAllStudents();
    StudentDto saveStudent(StudentDto studentDto);
}