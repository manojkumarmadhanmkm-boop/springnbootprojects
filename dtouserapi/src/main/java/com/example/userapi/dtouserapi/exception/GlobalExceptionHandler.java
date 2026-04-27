package com.example.userapi.dtouserapi.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    

	@ExceptionHandler(UsernotFoundException.class)
    public ResponseEntity<Object> handleUserNotFound(UsernotFoundException user)
    {
        Map<String,Object> body=new HashMap<>();
        body.put("message",user.getMessage());
        body.put("status","no found");

        return new ResponseEntity<>(body,HttpStatus.NOT_FOUND);

    }
    
}
