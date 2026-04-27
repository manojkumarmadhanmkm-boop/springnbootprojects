package com.example.coffeeshop.coffee_shop.model;

@Entity
public class Coffee {
    private String name;
    @Id
    private String CoffeeShopId;
    private int price;
    private static int count;
    
    public Coffee(String name,int price)
    {
        this.name=name;
        this.CoffeeShopId=String.format("C%03d",++count);
        this.price=price;
    }
    public String getName(){
        return this.name;
    }
    public int getPrice()
    {
        return this.price;
    } 
    public String getId(){
        return this.CoffeeShopId;
    }
    @Override
    public String toString()
    {
        return "the name is"+name+" and the price is "+price;
    }
}
