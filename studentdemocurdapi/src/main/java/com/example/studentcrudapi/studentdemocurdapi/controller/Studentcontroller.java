package com.example.studentcrudapi.studentdemocurdapi.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.studentcrudapi.studentdemocurdapi.Repository.StudentRepository;
import com.example.studentcrudapi.studentdemocurdapi.model.Student;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/student")
public class Studentcontroller {
    private final StudentRepository repo;
    public Studentcontroller(StudentRepository repo)
    {
        this.repo=repo;
    }

    @GetMapping
    public List<Student> getAllStudent()
    {
        return repo.findAll();
    }
    
    @PostMapping
    public void create(@RequestBody Student stu)
    {
        repo.save(stu);
    }
    
    @PutMapping("{id}")
    public void update(@RequestBody Student st,@PathVariable Long id)
    {
        st.setId(id);
        repo.save(st);
    }
    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id)
    {
        repo.deleteById(id);
    }
    
}
