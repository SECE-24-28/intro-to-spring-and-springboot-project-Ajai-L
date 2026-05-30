package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Student {

    public int age;
    public void study() {
        System.out.println("Whatever");
    }
    public Student() {
        System.out.println("Student Object created");
    }
}
