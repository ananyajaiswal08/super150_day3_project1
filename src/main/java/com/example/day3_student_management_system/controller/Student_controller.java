package com.example.day3_student_management_system.controller;

import com.example.day3_student_management_system.model.Student_model;
import com.example.day3_student_management_system.service.Student_service;
import org.springframework.web.bind.annotation.*;

import java.util.*;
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
    @GetMapping("/students")
    public List<Student_model>  getStudents(){
        return service.getStudent();
    }
    @PutMapping("/update/{id}")
    public Student_model updateStudent(@PathVariable String id,@RequestBody Student_model student){
        return service.updateStudent(id, student);
    }
    @DeleteMapping("/delete/{id}")
    public Student_model deleteStudent(@PathVariable String id){
        return service.deleteStudent(id);

    }
}
