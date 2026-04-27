package com.example.coffeeshop.coffee_shop.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.coffeeshop.coffee_shop.model.Coffee;
import com.example.coffeeshop.coffee_shop.service.CofeeService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class CoffeeController {
    private final CofeeService coffee;
    public CoffeeController(CofeeService cofeeService)
    {
        this.coffee=cofeeService;
    }
    
    @GetMapping("/getAllCoffee")
    public List<Coffee> getName(String name)
    {
        return this.coffee.getAllCoffee();
    }
    

    @GetMapping("/search")
    public ResponseEntity<Coffee> getCoffeebyName(@RequestParam String name){
        Coffee type=coffee.getCoffeeByName(name);
        if(type!=null)
        {
            return ResponseEntity.ok(type);
        }
        else{
            return ResponseEntity.notFound().build();
        }

    }
    

}
