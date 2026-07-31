package edu.kavi.service;

import edu.kavi.dto.RequestDto.StudentRequest;
import java.util.List;

public interface StudentService {
    List<StudentRequest> getAllStudents();
    StudentRequest saveStudent(StudentRequest studentDto);
}