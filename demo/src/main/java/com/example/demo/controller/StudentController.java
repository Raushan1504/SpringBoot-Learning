package com.example.demo.controller;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    //CREATE STUDENT
    @PostMapping("/create")
    public ResponseEntity<Student> create(@RequestBody Student student){
        Student stud1 = studentService.createStudent(student);
        if(stud1 == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(stud1, HttpStatus.OK);
    }

    //READ PARTICULAR STUDENT
    @GetMapping("/get")
    public ResponseEntity<Student> getById(@RequestParam Long id){
        Student stud1 = studentService.getStudent(id);
        if(stud1 == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(stud1, HttpStatus.OK);

    }

    //READ ALL STUDENT
    @GetMapping("/get")
    public  ResponseEntity<List> getAllStudent(){
        List<Student> stud1 = studentService.getAllStudent();
        if(stud1.isEmpty() ){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(stud1, HttpStatus.OK);
    }

    //UPDATE STUDENT
    @PutMapping("/update")
    public ResponseEntity<Student> update(@RequestParam Long id,@RequestBody Student student){
        Student stud1 = studentService.updateRecord(id, student);
        if(stud1 == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(stud1, HttpStatus.OK);
    }

    //DELETE STUDENT
    @DeleteMapping("/delete")
    public String delete(@RequestParam Long id){
        Boolean stud1 = studentService.deleteStudent(id);
        if(!stud1){
            return "Student not found";
        }
        return "Student deleted";
    }


    //SOFT-DELETE
    @PatchMapping("/soft-delete")
    public String soft_delete(@RequestParam Long id){
        Boolean stud1 = studentService.softDeleteStudent(id);
        if(!stud1){
            return "Student not found";
        }
        return "Student deleted";
    }

}
