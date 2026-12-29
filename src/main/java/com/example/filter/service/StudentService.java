package com.example.filter.service;

import org.springframework.stereotype.Service;

import com.example.filter.dto.Student;

@Service
public class StudentService {

    public void createStudent(Student student) {
        System.out.println("Student created in Student service");
        System.out.println(student.getId());
        System.out.println(student.getName());
        System.out.println(student.getEmail());

        // try {
        // Thread.sleep(2000);
        // } catch (InterruptedException e) {
        // }
    }
}
