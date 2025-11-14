package com.studentmanagement.demo.Service;


import com.studentmanagement.demo.DTO.AddCourseRequestDto;
import com.studentmanagement.demo.DTO.CourseDto;
import com.studentmanagement.demo.Entity.Course;
import com.studentmanagement.demo.Repository.CourseRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;

    public CourseServiceImpl(CourseRepository courseRepository, ModelMapper modelMapper) {
        this.courseRepository = courseRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<CourseDto> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(c -> modelMapper.map(c, CourseDto.class))
                .toList();
    }

    @Override
    public CourseDto getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + id));
        return modelMapper.map(course, CourseDto.class);
    }

    @Override
    public CourseDto createCourse(AddCourseRequestDto dto) {
        Course course = modelMapper.map(dto, Course.class);
        Course saved = courseRepository.save(course);
        return modelMapper.map(saved, CourseDto.class);
    }

    @Override
    public CourseDto updateCourse(Long id, AddCourseRequestDto dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + id));
        modelMapper.map(dto, course);
        Course saved = courseRepository.save(course);
        return modelMapper.map(saved, CourseDto.class);
    }

    @Override
    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + id));
        courseRepository.delete(course);
    }
}
