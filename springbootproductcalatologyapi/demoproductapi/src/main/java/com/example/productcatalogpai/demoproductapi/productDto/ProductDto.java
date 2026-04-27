package com.example.productcatalogpai.demoproductapi.productDto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductDto {

    @NotBlank(message="name should not blank")
    @Size(min =2 ,max=15 ,message = "name should be inbetween 2 and 15")
    private String name;

    @NotNull(message ="price should not be not null")
    @Positive(message ="price must be greater than zero")
    private int price;

    @NotBlank(message="cataogy should be not null")
    private String catogory;

    @Min(value=0,message ="quantity should not be less than zero")
    private Integer quantity;
    
    
}
