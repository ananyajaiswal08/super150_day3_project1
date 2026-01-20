package com.example.day3_student_management_system.service;

import com.example.day3_student_management_system.model.Student_model;
import com.example.day3_student_management_system.repository.Student_repository;
import org.springframework.stereotype.Service;

@Service
public class Student_service {
    private final  Student_repository repository;


    public Student_service(Student_repository repository) {
        this.repository = repository;
    }
    public  Student_model addStudent(Student_model student) {
        return repository.save(student);

    }
}
