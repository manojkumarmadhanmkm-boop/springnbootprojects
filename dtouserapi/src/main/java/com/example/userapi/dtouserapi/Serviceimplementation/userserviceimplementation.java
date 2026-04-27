package com.example.userapi.dtouserapi.Serviceimplementation;

import org.springframework.stereotype.Service;

import com.example.userapi.dtouserapi.dto.Userreposedto;
import com.example.userapi.dtouserapi.exception.UsernotFoundException;
import com.example.userapi.dtouserapi.model.UserDto;
import com.example.userapi.dtouserapi.serviceinterface.userService;

@Service
public class userserviceimplementation implements userService{
    @Override
    public Userreposedto saveuser(UserDto dto){
        if (dto.getName().equalsIgnoreCase("Admin")) {
        throw new UsernotFoundException("The name 'Admin' is reserved and cannot be used!");
    }
        Userreposedto d1=new Userreposedto();
        d1.setName(dto.getName());
        d1.setEmail(dto.getEmail());
        return d1;
        
    }
    
}
