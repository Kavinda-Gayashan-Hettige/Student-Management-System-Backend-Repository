package edu.kavi.service.impl;

import edu.kavi.dto.RequestDto.CourseRequest;
import edu.kavi.entity.Course;
import edu.kavi.repository.CourseRepository;
import edu.kavi.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public List<CourseRequest> getAllCourses() {
        List<Course> courses = courseRepository.findAll();
        return courses.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public CourseRequest saveCourse(CourseRequest courseDto) {


        if (courseRepository.existsByCourseCode(courseDto.getCourseCode())) {
            throw new RuntimeException("Error: Course code '" + courseDto.getCourseCode() + "' already exists!");
        }


        Course course = mapToEntity(courseDto);
        Course savedCourse = courseRepository.save(course);
        return mapToDto(savedCourse);
    }

    @Override
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }

    private CourseRequest mapToDto(Course course) {
        CourseRequest dto = new CourseRequest();
        dto.setId(course.getId());
        dto.setCourseName(course.getCourseName());
        dto.setCourseCode(course.getCourseCode());
        dto.setDescription(course.getDescription());
        return dto;
    }

    private Course mapToEntity(CourseRequest dto) {
        Course course = new Course();
        course.setId(dto.getId());
        course.setCourseName(dto.getCourseName());
        course.setCourseCode(dto.getCourseCode());
        course.setDescription(dto.getDescription());
        return course;
    }
}