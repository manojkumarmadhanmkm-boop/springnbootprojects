package com.example.coffeeshop.coffee_shop.service;

import com.example.coffeeshop.coffee_shop.CoffeeRepository.RepositoryCoffee;
import com.example.coffeeshop.coffee_shop.controller.CoffeeController;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.coffeeshop.coffee_shop.model.Coffee;

@Service
public class CofeeService {

   
    private RepositoryCoffee repositoryCoffee;

    public CofeeService(RepositoryCoffee repositoryCoffee)
    {
        this.repositoryCoffee=repositoryCoffee;
        
    }

    public List<Coffee> getAllCoffee()
    {
        return repositoryCoffee.findAll();
    }

    public Coffee getCoffeeByName(String name)
    {
        return repositoryCoffee.findAll().stream().filter(c -> c.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    
}
