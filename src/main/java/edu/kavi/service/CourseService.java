package edu.kavi.service;

import edu.kavi.dto.RequestDto.CourseRequest;
import java.util.List;

public interface CourseService {
    List<CourseRequest> getAllCourses();
    CourseRequest saveCourse(CourseRequest courseDto);

    void deleteCourse(Long id);
}