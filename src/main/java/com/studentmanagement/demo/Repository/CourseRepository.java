package com.studentmanagement.demo.Repository;


import com.studentmanagement.demo.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // add custom queries later if needed
}
