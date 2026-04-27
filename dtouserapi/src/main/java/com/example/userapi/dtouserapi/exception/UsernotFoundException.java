package com.example.userapi.dtouserapi.exception;

public class UsernotFoundException extends RuntimeException{
    public UsernotFoundException(String message){
        super(message);
    }
}
