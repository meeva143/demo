package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository){
        this.repository=repository;
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student){
        return repository.save(student);
    }

    @GetMapping
    public List<Student> getStudents(){
        return repository.findAll();
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
        repository.deleteById(id);
    }
}
