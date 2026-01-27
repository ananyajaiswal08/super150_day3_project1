package com.example.day3_student_management_system.service;

import com.example.day3_student_management_system.model.Student_model;
import com.example.day3_student_management_system.repository.Student_repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;
@Service
public class Student_service {
    private final  Student_repository repository;


    public Student_service(Student_repository repository) {
        this.repository = repository;
    }
    public  Student_model addStudent(Student_model student) {
        return repository.save(student);

    }
    //Display student
    public List<Student_model> getStudent(){
        return repository.findAll();
    }
    //update
    public Student_model updateStudent(String id,Student_model student){
        Student_model existingStudent=repository.findById(id)
                .orElseThrow(()-> new RuntimeException("No Student found"));
        existingStudent.setName(student.getName());
        existingStudent.setAge(student.getAge());
        existingStudent.setEmail(student.getEmail());
        return repository.save(existingStudent);
    }
    //delete
    public Student_model deleteStudent(String id){
        Student_model existingStudent=repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        repository.delete(existingStudent);
        return existingStudent;

    }
}
