package com.example.skill4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainXML {
    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring.xml");

        StudentXML s1 = context.getBean("student1", StudentXML.class);
        StudentXML s2 = context.getBean("student2", StudentXML.class);

        System.out.println("---- Constructor Injection ----");
        s1.display();

        System.out.println("\n---- Setter Injection ----");
        s2.display();
    }
}