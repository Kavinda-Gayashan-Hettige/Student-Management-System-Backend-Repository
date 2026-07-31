package edu.kavi.controller;

import edu.kavi.dto.RequestDto.StudentRequest;
import edu.kavi.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<StudentRequest> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
    public StudentRequest createStudent(@RequestBody StudentRequest studentDto) {
        return studentService.saveStudent(studentDto);
    }
}
