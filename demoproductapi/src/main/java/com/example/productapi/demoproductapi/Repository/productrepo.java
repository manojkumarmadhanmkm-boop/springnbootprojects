package com.example.productapi.demoproductapi.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.productapi.demoproductapi.DTOentities.product;

public interface productrepo extends JpaRepository<product,Long>{
    
}
