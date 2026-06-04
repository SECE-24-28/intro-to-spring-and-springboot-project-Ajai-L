package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    Pen p;
    @Autowired
    public void setP (Pen p){
        this.p = p;
    }

    public int age;
    public void study() {
        System.out.println("Whatever");
    }
    public void write() {
        System.out.println("write using pen");
    }
    public Student() {
        System.out.println("Student Object created");
    }
}
