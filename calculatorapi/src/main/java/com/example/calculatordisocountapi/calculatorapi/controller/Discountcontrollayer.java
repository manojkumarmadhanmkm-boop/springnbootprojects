package com.example.calculatordisocountapi.calculatorapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.calculatordisocountapi.calculatorapi.model.DiscountRequest;
import com.example.calculatordisocountapi.calculatorapi.service.DiscountService;
import com.example.calculatordisocountapi.calculatorapi.serviceimple.Discountserviceimple;

@RestController
public class Discountcontrollayer {
    @Autowired
    private DiscountService service;

    @PostMapping("/calculate")
    public int getdiscountprice(@RequestBody DiscountRequest request)
    {
        return service.calculatefinalprice(request);
    }
}
