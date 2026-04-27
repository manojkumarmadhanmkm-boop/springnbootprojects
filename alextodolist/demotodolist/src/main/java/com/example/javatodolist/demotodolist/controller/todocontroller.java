package com.example.javatodolist.demotodolist.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.javatodolist.demotodolist.Model.todoList;
import com.example.javatodolist.demotodolist.service.todoService;

@RestController
@RequestMapping("/todo")
public class todocontroller {
    private todoService service;
    public todocontroller(todoService serive)
    {
        this.service=serive;
    }
    @PostMapping
    public ResponseEntity<todoList> createnewtodoList(@RequestBody todoList to)
    {
        return new ResponseEntity<>(service.addtask(to),HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public ResponseEntity<todoList> gettodobyId(@PathVariable Long id)
    {
        return ResponseEntity.ok(service.findtodobyId(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<todoList> putTodoLiust(@PathVariable Long id,@RequestBody todoList to)
    {
        return ResponseEntity.ok(service.upLodolist(id, to));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletetodoLost(@PathVariable Long Id)
    {
        service.deletetask(Id);
        return ResponseEntity.ok("service was de;eted");
    }

}


