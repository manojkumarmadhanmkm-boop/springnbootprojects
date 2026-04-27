package com.example.productcatalogpai.demoproductapi.service;

import java.util.List;

import org.springframework.boot.autoconfigure.kafka.KafkaProperties.Producer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.productcatalogpai.demoproductapi.model.product;
import com.example.productcatalogpai.demoproductapi.productDto.ProductDto;
import com.example.productcatalogpai.demoproductapi.repository.productrepository;

@Service
public class productService {
    private final productrepository repo;

    public productService(productrepository repo)
    {
        this.repo=repo;
    }

    public product saveProduct(ProductDto pro)
    {
        product products=product.builder().name(pro.getName())
                                        .price(pro.getPrice())
                                        .catogory(pro.getCatogory())
                                        .quantity(pro.getQuantity())
                                        .build();
        return repo.save(products);
    }

    public List<product> getAllProducts()
    {
        return repo.findAll();
    }
    public product getById(Long id){
        return repo.findById(id).orElseThrow(()-> new RuntimeException("the seatch id is not found"));
    
    }
    public product updateProduct(Long id,ProductDto details)
    {
        product existing=repo.findById(id)
        .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        if (details.getName() != null) { existing.setName(details.getName()); }
    if (details.getCatogory() != null) { existing.setCatogory(details.getCatogory()); }
    if (details.getPrice() != 0) { existing.setPrice(details.getPrice()); } // int defaults to 0
    if (details.getQuantity() != null) { existing.setQuantity(details.getQuantity()); }

    return repo.save(existing);
    }
    public void deleteByids(Long id)
    {
        product p=repo.findById(id).
        orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        repo.deleteById(id);
        
    }

}
