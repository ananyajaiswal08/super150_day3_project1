package com.example.day3_student_management_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Student_controller {
    @GetMapping("homepage")
    public String student(){
        return "Homepage for students";
    }
}
