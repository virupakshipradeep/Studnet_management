package com.studentmanagement.demo.Service;

import com.studentmanagement.demo.DTO.AddStudentRequestDto;
import com.studentmanagement.demo.DTO.StudentDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface Servicee {

    List<StudentDto> getAllStudents();

     StudentDto getStudentById(Long Id);

     StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

     StudentDto updateStudent(Long Id,AddStudentRequestDto addStudentRequestDto);

     void  deleteStudentById(Long id);

     StudentDto updateStudentP(Long id, Map<String,Object> updates);

   public StudentDto enrollStudentInCourse(Long studentId, Long courseId);

   public StudentDto unenrollStudentFromCourse(Long studentId, Long courseId);
}
