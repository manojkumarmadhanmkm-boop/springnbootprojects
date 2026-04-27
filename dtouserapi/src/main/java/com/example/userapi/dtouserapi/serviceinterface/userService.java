package com.example.userapi.dtouserapi.serviceinterface;

import com.example.userapi.dtouserapi.dto.Userreposedto;
import com.example.userapi.dtouserapi.model.UserDto;

public interface userService {
    public Userreposedto saveuser(UserDto user);
}
