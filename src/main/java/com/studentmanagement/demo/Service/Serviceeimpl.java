package com.studentmanagement.demo.Service;

import com.studentmanagement.demo.DTO.AddStudentRequestDto;
import com.studentmanagement.demo.DTO.StudentDto;
import com.studentmanagement.demo.Entity.Course;
import com.studentmanagement.demo.Entity.Student;
import com.studentmanagement.demo.Repository.CourseRepository;
import com.studentmanagement.demo.Repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service


public class Serviceeimpl implements Servicee {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    private  final CourseRepository courseRepository;

    public Serviceeimpl(StudentRepository studentRepository, ModelMapper modelMapper,CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
        this.courseRepository=courseRepository;
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> studentList=studentRepository.findAll();
        studentList.forEach(s -> s.getCourses().size());

        return  studentList
                .stream()
                .map(student ->modelMapper.map(student,StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long Id) {
        Student student=studentRepository.findById(Id).orElseThrow(()->new IllegalArgumentException("Not found with this id"));

        student.getCourses().size();
         return modelMapper.map(student,StudentDto.class);


    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent=modelMapper.map(addStudentRequestDto,Student.class);

        Student student=studentRepository.save(newStudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto updateStudent(Long Id, AddStudentRequestDto addStudentRequestDto) {

        Student student=studentRepository.findById(Id).orElseThrow(()->new IllegalArgumentException("student not found"));

      modelMapper.map(addStudentRequestDto,student);
      student=studentRepository.save(student);
      return modelMapper.map(student,StudentDto.class);

    }

    @Override
    public void deleteStudentById(Long id) {
        Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("nott found with "+id));

        studentRepository.delete(student);
    }

    @Override
    public StudentDto updateStudentP(Long id, Map<String,Object> updates) {
        Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("nott found with "+id));

         updates.forEach((fields,values)-> {
             switch (fields) {
                 case "name":
                     student.setName((String) values);
                     break;
                 case "email":
                     student.setEmail((String) values);
                     break;
                 default:
                     throw new IllegalArgumentException("student not found");
             }

         } );
         Student savedstudent=studentRepository.save(student);
         StudentDto studentDto=modelMapper.map(savedstudent,StudentDto.class);
         return studentDto;
    }


    @Transactional
    @Override
    public StudentDto enrollStudentInCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));

        student.getCourses().add(course); // add course
        course.getStudents().add(student); // maintain bidirectional mapping

        Student saved = studentRepository.save(student);
        return modelMapper.map(saved, StudentDto.class);
    }

    // Unenroll a student from a course

    @Transactional
    @Override
    public StudentDto unenrollStudentFromCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));

        student.getCourses().remove(course); // remove course
        course.getStudents().remove(student); // maintain bidirectional mapping

        Student saved = studentRepository.save(student);
        return modelMapper.map(saved, StudentDto.class);
    }


}
