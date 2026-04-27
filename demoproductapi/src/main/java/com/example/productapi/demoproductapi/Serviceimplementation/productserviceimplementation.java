package com.example.productapi.demoproductapi.Serviceimplementation;

import org.springframework.stereotype.Service;

import com.example.productapi.demoproductapi.DTOentities.product;
import com.example.productapi.demoproductapi.DTOresponse.productDtoresponse;
import com.example.productapi.demoproductapi.Repository.productrepo;
import com.example.productapi.demoproductapi.Serviceinterface.productService;

@Service
public class productserviceimplementation implements productService{

    private final productrepo repo;
    public productserviceimplementation(productrepo repo)
    {
        this.repo=repo;
    }
    @Override
    public productDtoresponse getprice(product p)
    {
        product save=repo.save(p);
        productDtoresponse t=new productDtoresponse();
        int price=(save.getPrice()*save.getDiscountpresentage())/100;
        t.setName(save.getName());
        t.setPrice(price);
        return t;


    }
    
}
