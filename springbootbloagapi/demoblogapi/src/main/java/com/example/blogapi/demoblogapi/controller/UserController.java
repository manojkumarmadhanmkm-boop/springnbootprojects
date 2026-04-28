package com.example.blogapi.demoblogapi.controller;

import java.net.http.HttpRequest;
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

import com.example.blogapi.demoblogapi.Dto.UserDto;
import com.example.blogapi.demoblogapi.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/User")
public class UserController {
    
    private final UserService service;

    public UserController(UserService service)
    {
        this.service=service;
    }

    @PostMapping
    public ResponseEntity<UserDto> create(@Valid @RequestBody UserDto dto)
    {
        return new ResponseEntity<>(service.SaveUser(dto),HttpStatus.CREATED);

    }
    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUser()
    {
        return ResponseEntity.ok(service.getallUser());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> GetuserbyId(@PathVariable Long id)
    {
        return ResponseEntity.ok(service.UserfindById(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletedUser(@PathVariable Long id)
    {
        service.deleteUser(id);
        return ResponseEntity.ok("User deleted sucessfuly");
    }
}
