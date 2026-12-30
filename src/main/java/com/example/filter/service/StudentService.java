package com.example.filter.service;

import org.springframework.stereotype.Service;

import com.example.filter.dto.Student;
import com.example.filter.dto.StudentResponseDTO;

@Service
public class StudentService {

    public StudentResponseDTO createStudent(Student student) {
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();

        studentResponseDTO.setName(student.getName());
        studentResponseDTO.setMessage("Student created successfully");
        return studentResponseDTO;
    }
}
