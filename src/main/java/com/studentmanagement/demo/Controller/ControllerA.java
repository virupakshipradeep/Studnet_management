package com.studentmanagement.demo.Controller;

import com.studentmanagement.demo.DTO.AddStudentRequestDto;
import com.studentmanagement.demo.DTO.StudentDto;
import com.studentmanagement.demo.Service.Servicee;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@EnableMethodSecurity
@RequestMapping("/students")
public class ControllerA {

  private final Servicee servicee;
  private final ModelMapper modelMapper;

    public ControllerA(Servicee serviceeimpl, ModelMapper modelMapper) {
        this.servicee = serviceeimpl;
        this.modelMapper = modelMapper;
    }


    @GetMapping()
    public List<StudentDto> getStudent(){

        return servicee.getAllStudents();
    }


    @GetMapping("/{Id}")
    public StudentDto getStudentById(@PathVariable Long Id){
        return servicee.getStudentById(Id);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/students")
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody AddStudentRequestDto addStudentRequestDto){
        System.out.println("Received DTO: " + addStudentRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(servicee.createNewStudent(addStudentRequestDto));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id){
        return ResponseEntity.noContent().build();

    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{Id}")

    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long Id,@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.ok(servicee.updateStudent(Id,addStudentRequestDto));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudentP(@PathVariable Long id,@RequestBody Map<String,Object> updates){
        return ResponseEntity.ok(servicee. updateStudentP( id,updates));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<StudentDto> enrollStudentInCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        StudentDto updatedStudent = servicee.enrollStudentInCourse(studentId, courseId);
        return ResponseEntity.status(HttpStatus.OK).body(updatedStudent);
    }

    // Unenroll student from a course
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<StudentDto> unenrollStudentFromCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        StudentDto updatedStudent = servicee.unenrollStudentFromCourse(studentId, courseId);
        return ResponseEntity.status(HttpStatus.OK).body(updatedStudent);
    }

}
