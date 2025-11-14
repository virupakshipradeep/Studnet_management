package com.studentmanagement.demo.Service;


import com.studentmanagement.demo.DTO.AddCourseRequestDto;
import com.studentmanagement.demo.DTO.CourseDto;

import java.util.List;

public interface CourseService {
    List<CourseDto> getAllCourses();
    CourseDto getCourseById(Long id);
    CourseDto createCourse(AddCourseRequestDto dto);
    CourseDto updateCourse(Long id, AddCourseRequestDto dto);
    void deleteCourse(Long id);
}
