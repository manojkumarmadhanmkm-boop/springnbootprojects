package com.example.productapicatalg.productapicatalog.serviceimplementation;

import org.springframework.stereotype.Service;

import com.example.productapicatalg.productapicatalog.Service.service;
import com.example.productapicatalg.productapicatalog.model.Productentity;
import com.example.productapicatalg.productapicatalog.model.prodcutreponse;

@Service
public class ServiceImlementation implements service{
   
    public ServiceImlementation(productrepository repo)
    {
        this.repo=repo;
    }

   
    @Override
    public prodcutreponse price(Productentity entity)
    {
        prodcutreponse t=new prodcutreponse();
        
        t.getPrice((entity.getPrice()*entity.getDiscount())/100);
    
        
        return t;
    }

    @Override
    public prodcutreponse Quantitystate(Productentity pro)
    {
        prodcutreponse t=new prodcutreponse();
        t.setQuantity(pro.getQuantity()-1);
        return prodcutreponse;
    }

    
}
