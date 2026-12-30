package com.example.filter.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.filter.dto.Student;
import com.example.filter.dto.StudentResponseDTO;
import com.example.filter.service.StudentService;

@RestController
@RequestMapping("api/students")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(@RequestBody Student student) {
        StudentResponseDTO studentResponseDTO = studentService.createStudent(student);
        return ResponseEntity.ok(studentResponseDTO);
    }
}
