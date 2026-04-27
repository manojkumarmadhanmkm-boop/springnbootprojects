package com.example.javatodolist.demotodolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.javatodolist.demotodolist.Model.todoList;

public interface todoRespository extends JpaRepository<todoList,Long>{
    
}
