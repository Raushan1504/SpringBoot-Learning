package com.example.demo.service;


import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;
//to tell springboot this is a service class


@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;

    }


    public Student createStudent(Student student) {
        student.setiSdeleted(false);
        String rollNo = student.getRANO();

        int RANO = Integer.parseInt(rollNo);
        if(RANO < 100 || RANO > 1000) {
            return null;
        }
        Student StudeResp = studentRepository.save(student);
        return StudeResp;
    }


    public Student getStudent(Long id) {
        Optional<Student> sp = studentRepository.findById(id);
        if(sp.isPresent()&& sp.get().getiSdeleted()!=false) {
            return sp.get();
        }

        return null;

    }
    public List<Student> getAllStudent() {
        List<Student> studentData = studentRepository.findAll();

        if (studentData.isEmpty()) {
            return null;
        }

        return studentData;
    }
    public Student updateRecord(Long id, Student updateStudent) {

            updateStudent.setiSdeleted(false);
            Student oldstudent = getStudent(id);
            if(oldstudent == null) {
                return null;
            }

            oldstudent.setName(updateStudent.getName());
            oldstudent.setAge(updateStudent.getAge());
            oldstudent.setSubject(updateStudent.getSubject());
            oldstudent.setEmail(updateStudent.getEmail());
            oldstudent.setRANO(updateStudent.getRANO());



            return studentRepository.save(oldstudent);




    }


    public Boolean deleteStudent(Long id) {
         Boolean student = studentRepository.findById(id).isPresent();
         if(!student) {
             return false;
         }
         studentRepository.deleteById(id);
         return true;
    }


    public Boolean softDeleteStudent(Long id) {
        Optional<Student> student = studentRepository.findByIdAndIsDeleteFalse(id);
        if(!student.isPresent()) {
            return false;
        }
        Student stud =  student.get();
        stud.setiSdeleted(true);
        studentRepository.save(stud);
        return true;

    }

}