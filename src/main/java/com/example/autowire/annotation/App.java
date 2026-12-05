package com.example.autowire.annotation;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    static void main(String[] args) {
        ApplicationContext context= new AnnotationConfigApplicationContext(appconfig.class);

        employee1 e = (employee1) context.getBean("employee1");
        manager m = (manager) context.getBean("manager");

        System.out.println(e.toString());
        System.out.println(m.toString());
    }
}
