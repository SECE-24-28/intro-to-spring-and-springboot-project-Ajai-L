package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(DemoApplication.class, args);


		Student s1 = new Student();
		s1.age = 21;
		s1.study();

		Student s2 = context.getBean(Student.class);
		s2.study();
	}
}