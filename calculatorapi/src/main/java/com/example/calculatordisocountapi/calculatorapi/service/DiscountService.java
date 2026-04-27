package com.example.calculatordisocountapi.calculatorapi.service;

import com.example.calculatordisocountapi.calculatorapi.model.DiscountRequest;

public interface DiscountService {

    public int calculatefinalprice(DiscountRequest request);
}
