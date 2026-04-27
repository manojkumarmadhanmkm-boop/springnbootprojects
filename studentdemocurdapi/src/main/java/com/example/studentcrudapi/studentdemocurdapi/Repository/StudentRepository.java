package com.example.studentcrudapi.studentdemocurdapi.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentcrudapi.studentdemocurdapi.model.Student;

public interface StudentRepository extends JpaRepository<Student,Long>{
    
}
