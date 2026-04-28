package com.example.blogapi.demoblogapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.blogapi.demoblogapi.model.Post;

public interface Postrepo extends JpaRepository<Post,Long>{
    List<Post> findByUserId(long id);
}
