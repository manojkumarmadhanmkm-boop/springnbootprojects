package com.example.calculatordisocountapi.calculatorapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiscountRequest {
    
    private int originalprice;
    private int discountpercentage;
}
