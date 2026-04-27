package com.example.helloworldcompany.helloworld;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class helloworldcontroller {
    @GetMapping("/hello")
    public String printHelloworld()
    {
        return "hi world,Hello world";
    }
    
    
    
}
