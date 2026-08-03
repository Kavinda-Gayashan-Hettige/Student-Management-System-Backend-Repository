package edu.kavi.controller;

import edu.kavi.dto.RequestDto.CourseRequest;
import edu.kavi.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "http://localhost:3000")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public List<CourseRequest> getAllCourses() {
        return courseService.getAllCourses();
    }

    @PostMapping
    public CourseRequest createCourse(@RequestBody CourseRequest courseDto) {
        return courseService.saveCourse(courseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok("Course deleted successfully!");
    }
}