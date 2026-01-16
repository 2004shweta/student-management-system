package com.example.demo.controller;


import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/students")
public class StudentController {
     @Autowired
    private StudentService service;

     @PostMapping
     public Student addStudent(@RequestBody Student student){
         return service.saveStudent(student);
     }
     @GetMapping
     public List<Student> getAllStudents(){
         return service.getAllStudents();
     }

     @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){
         return  service.getStudentById(id);
     }
     @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){
         return service.updateStudent(id, student);
     }

     @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id){
         service.deleteStudentById(id);
         return "Student with id: "+id+" has been deleted";
     }
}
