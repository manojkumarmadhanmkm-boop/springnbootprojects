package com.example.productapi.demoproductapi.Serviceinterface;

import com.example.productapi.demoproductapi.DTOentities.product;
import com.example.productapi.demoproductapi.DTOresponse.productDtoresponse;

public interface productService {
    public productDtoresponse getprice(product p);
}
