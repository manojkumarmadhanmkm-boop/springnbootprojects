package com.example.calculatordisocountapi.calculatorapi.serviceimple;

import org.springframework.stereotype.Service;

import com.example.calculatordisocountapi.calculatorapi.model.DiscountRequest;
import com.example.calculatordisocountapi.calculatorapi.service.DiscountService;

@Service
public class Discountserviceimple implements DiscountService{
    
    @Override
    public int calculatefinalprice(DiscountRequest request)
    {
        int ans=(request.getOriginalprice()*request.getDiscountpercentage())/100;
        return request.getOriginalprice()-ans;
    }
}
