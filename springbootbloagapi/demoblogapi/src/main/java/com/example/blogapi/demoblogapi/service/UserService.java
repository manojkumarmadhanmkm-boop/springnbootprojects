package com.example.blogapi.demoblogapi.service;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.blogapi.demoblogapi.Dto.UserDto;
import com.example.blogapi.demoblogapi.model.User;
import com.example.blogapi.demoblogapi.repository.Userrepo;

import jakarta.validation.constraints.NotNull;

@Service
public class UserService {
    
    private final Userrepo repo;
    public UserService(Userrepo repo)
    {
        this.repo=repo;
    }

    public UserDto SaveUser(UserDto user)
    {
        User create=User.builder().name(user.getName()).emailId(user.getEmailId()).build();
        User save=repo.save(create);
        return MaptoDto(save);
    }
    public UserDto UserfindById(Long id)
    {
        User use=repo.findById(id).orElseThrow(() -> new RuntimeException("the user is not found"));
        return MaptoDto(use);
    }
    public List<UserDto> getallUser()
    {
        return repo.findAll().stream().map(this::MaptoDto).collect(Collectors.toList());
        
    }
    public void deleteUser(Long id)
    {

        User finds=repo.findById(id).orElseThrow(()->new RuntimeException("the user is not found"));
        repo.delete(finds);
    }
    private UserDto MaptoDto(User user)
    {
        return UserDto.builder().id(user.getId()).name(user.getName()).emailId(user.getEmailId()).build();
    }
}
