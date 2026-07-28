package edu.kavi.service;

import edu.kavi.dto.CourseDto;
import java.util.List;

public interface CourseService {
    List<CourseDto> getAllCourses();
    CourseDto saveCourse(CourseDto courseDto);
}