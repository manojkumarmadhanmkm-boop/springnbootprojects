package com.example.productapi.demoproductapi.COntroller;

import org.springframework.web.bind.annotation.PostMapping;

import com.example.productapi.demoproductapi.DTOentities.product;
import com.example.productapi.demoproductapi.DTOresponse.productDtoresponse;
import com.example.productapi.demoproductapi.Serviceinterface.productService;

public class productcontroller {
    private final productService service;
    public productcontroller(productService srvice)
    {
        this.service=srvice;
    }

    @PostMapping("/calculate")
    public productDtoresponse getproduct(product p)
    {
        return service.getprice(p);
    }

}
