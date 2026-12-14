package com.example.demo.repository;

import com.example.demo.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentRepository {
    public Student saveToDB(Student student){
        System.out.println("Inside student repository");
        //storing logic performed
        Student s1 = new Student();
        s1.setName("Raushan");
        s1.setAge(30);
        s1.setEmail("rk9296@srmist.edu.in");
        s1.setRANO("RA2411003010216");
        s1.setSubject("FLA");
        System.out.println("Exiting student repository");
       return s1;
    }
}
