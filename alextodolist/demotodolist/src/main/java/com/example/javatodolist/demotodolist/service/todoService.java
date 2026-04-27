package com.example.javatodolist.demotodolist.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.javatodolist.demotodolist.Model.todoList;
import com.example.javatodolist.demotodolist.repository.todoRespository;

@Service
public class todoService {
    private todoRespository repo;
    public todoService(todoRespository repo)
    {
        this.repo=repo;
    }
    
    public todoList addtask(todoList todo)
    {
        return repo.save(todo);
    }
    public List<todoList> getAllTask()
    {
        return repo.findAll();
    }

    public todoList findtodobyId(Long id)
    {
        return repo.findById(id).orElseThrow(()->new RuntimeException("the id was wrong"));
    }
    public todoList upLodolist(Long id,todoList to)
    {
        todoList now=findtodobyId(id);
        now.setName(to.getName());
        now.setDescption(to.getDescption());
        now.setCompleted(true);
        return repo.save(now);
    }
    public todoList makeitcomplete(Long id)
    {
        todoList now=findtodobyId(id);
        now.setCompleted(true);
        return repo.save(now);
    }
    public void deletetask(Long id)
    {
        todoList now=findtodobyId(id);
        repo.delete(now);

    }
}

