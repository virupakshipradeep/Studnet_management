package com.studentmanagement.demo.Controller;

import com.studentmanagement.demo.DTO.AddCourseRequestDto;
import com.studentmanagement.demo.DTO.CourseDto;
import com.studentmanagement.demo.Service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) { this.courseService = courseService; }

    @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    @GetMapping
    public List<CourseDto> getAll() { return courseService.getAllCourses(); }

    @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    @GetMapping("/{id}")
    public CourseDto getById(@PathVariable Long id) { return courseService.getCourseById(id); }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<CourseDto> create(@RequestBody AddCourseRequestDto dto) {
        CourseDto saved = courseService.createCourse(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{id}")
    public CourseDto update(@PathVariable Long id, @RequestBody AddCourseRequestDto dto) {
        return courseService.updateCourse(id, dto);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}
