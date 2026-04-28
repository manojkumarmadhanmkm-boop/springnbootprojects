package com.example.blogapi.demoblogapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.blogapi.demoblogapi.Dto.Postdto;
import com.example.blogapi.demoblogapi.service.PostService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/post")
public class PosTController {
    private final PostService service;
    public PosTController(PostService service)
    {
        this.service=service;
    }

    @PostMapping
    public ResponseEntity<Postdto> createpost(@Valid @RequestBody Postdto sto)
    {
        return new ResponseEntity<>(service.Addpost(sto),HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Postdto>> getAllpost(){
        return ResponseEntity.ok(service.findallpost());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePost(@PathVariable Long id)
    {
        service.deletepost(id);
        return ResponseEntity.ok("post was deleted");
    }
    
}
