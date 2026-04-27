package com.example.productcatalogpai.demoproductapi.golbalexception;

import java.net.http.HttpClient;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandlersss {
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> HandleValidation(MethodArgumentNotValidException ex)
    {
        Map<String,String> erros=new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err
            -> erros.put(err.getField(),err.getDefaultMessage())
        );
        return ResponseEntity.badRequest().body(erros);
    }


    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String,String>> handleNotFound(RuntimeException ex)
    {
        Map<String,String> res=new HashMap<>();
        res.put("error","Resourse not found ");
        res.put("status",ex.getMessage());
        return new ResponseEntity<>(res,HttpStatus.NOT_FOUND);
    }
}
