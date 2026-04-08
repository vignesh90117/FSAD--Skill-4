package com.example.skill4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAnnotation {
    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        StudentAnnotation s = context.getBean(StudentAnnotation.class);

        System.out.println("---- Annotation Injection ----");
        s.display();
    }
}