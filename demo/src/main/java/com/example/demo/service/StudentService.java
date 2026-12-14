package com.example.demo.service;


import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
//to tell springboot this is a service class


@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    //business logic
    public Student create(@RequestBody Student student) {
         Student data = studentRepository.saveToDB(student);


         return data;
    }
}
