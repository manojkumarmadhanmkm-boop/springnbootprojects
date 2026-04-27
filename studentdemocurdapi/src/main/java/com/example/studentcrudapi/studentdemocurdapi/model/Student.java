package com.example.studentcrudapi.studentdemocurdapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
     @Column(name="fullname" ,nullable = false)
    private String name;
    
    private String schoolName;
    public Student(){};
    public Student(String name,String schoolName)
    {
        this.name=name;
        this.schoolName=schoolName;
    }

   
    public String getName(){return this.name;}
    public Long getId(){return this.id;}
    public String getSchoolName(){return this.schoolName;}

    public void setName(String name){this.name=name;}
    public void setId(Long id){this.id=id;}
    public void setSchoolName(String schoolName){this.schoolName=schoolName;}

    public String toString()
    {
        return "name is "+name;
    }
}
