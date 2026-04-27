package com.example.productcatalogpai.demoproductapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.productcatalogpai.demoproductapi.model.product;

public interface productrepository extends JpaRepository<product,Long>{
    
}
