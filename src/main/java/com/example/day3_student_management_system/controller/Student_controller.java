package com.example.day3_student_management_system.controller;

import com.example.day3_student_management_system.model.Student_model;
import com.example.day3_student_management_system.service.Student_service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Student_controller {
    private final Student_service service;
    public Student_controller(Student_service service){
        this.service=service;
    }
    @PostMapping("add-student/")
    public Student_model addStudent(@RequestBody Student_model student){
        return  service.addStudent(student);
    }
}
