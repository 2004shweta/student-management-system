package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceIml implements StudentService {

    @Autowired
    private StudentRepository repository;
    public Student saveStudent(Student student) {
        return repository.save(student);
    }


    public List<Student> getAllStudents() {
        return repository.findAll();
    }


    public Student getStudentById(Long id) {
        return repository.findById(id).orElseThrow(()->new RuntimeException("Student not find"));
    }


    public Student updateStudent(Long id, Student student) {
        Student existing=getStudentById(id);
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setCourse(student.getCourse());
        return repository.save(existing);
    }


    public void deleteStudentById(Long id) {
        repository.deleteById(id);

    }
}
