package com.example.productapicatalg.productapicatalog.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Productentity
{
    private Long id;
    private String name;
    private int price;
    private int quantity;
    private int discount;
}