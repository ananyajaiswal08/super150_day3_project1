package com.example.day3_student_management_system.repository;

import com.example.day3_student_management_system.model.Student_model;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface Student_repository  extends MongoRepository <Student_model,String> {

}
