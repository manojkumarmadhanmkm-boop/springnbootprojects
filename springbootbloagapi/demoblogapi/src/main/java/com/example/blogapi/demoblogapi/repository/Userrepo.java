package com.example.blogapi.demoblogapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.blogapi.demoblogapi.model.User;

public interface Userrepo extends JpaRepository<User,Long>{
    
}
