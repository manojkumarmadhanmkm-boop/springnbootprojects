package com.example.userapi.dtouserapi.controllayer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.userapi.dtouserapi.dto.Userreposedto;
import com.example.userapi.dtouserapi.model.UserDto;
import com.example.userapi.dtouserapi.serviceinterface.userService;

@RestController
public class Usercontrol {
    @Autowired
    private userService service;

    @PostMapping("/save")
    public Userreposedto createprofile(@RequestBody UserDto dto)
    {
        return service.saveuser(dto);
    }
}
