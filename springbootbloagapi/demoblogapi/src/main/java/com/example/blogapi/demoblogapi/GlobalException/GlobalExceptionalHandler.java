package com.example.blogapi.demoblogapi.GlobalException;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionalHandler {



    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> HandleValidation(MethodArgumentNotValidException ex)
    {
        Map<String,String> erros=new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error-> erros.put(error.getField(),error.getDefaultMessage()));
        return new ResponseEntity<>(erros,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String,String>> HandlenotFound(RuntimeException ex)
    {
        Map<String,String> error=new HashMap<>();
        error.put("title", "Serach title is not found");
        error.put("error", ex.getMessage());
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }
    
}
