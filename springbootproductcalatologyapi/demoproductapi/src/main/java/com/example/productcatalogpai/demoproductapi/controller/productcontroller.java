package com.example.productcatalogpai.demoproductapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.productcatalogpai.demoproductapi.model.product;
import com.example.productcatalogpai.demoproductapi.productDto.ProductDto;
import com.example.productcatalogpai.demoproductapi.service.productService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class productcontroller {
    
    private final productService service;

    public productcontroller(productService service)
    {
        this.service=service;
    }

    @PostMapping
    public ResponseEntity<product> saveproduct(@Valid @RequestBody ProductDto pro)
    {
        return new ResponseEntity<>(service.saveProduct(pro),HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<product> getItemBuid(@PathVariable Long id)
    {
        return ResponseEntity.ok(service.getById(id));
    }
    @GetMapping
    public ResponseEntity<List<product>> listOfproduct()
    {
        return ResponseEntity.ok(service.getAllProducts());
    }

    @PutMapping("/{id}")
    public ResponseEntity<product> updatetheproduct(@PathVariable Long id,@Valid @RequestBody ProductDto pr)
    {
        return ResponseEntity.ok(service.updateProduct(id, pr));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteproductbyId(@PathVariable Long id)
    {
        service.deleteByids(id);
        return ResponseEntity.noContent().build();
    }

}



//return new ResponseEntity<>(service.addProduct(product), HttpStatus.CREATED)