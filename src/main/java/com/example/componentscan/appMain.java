package com.example.componentscan;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class appMain {
    static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("componentscan.xml");
        employee e = (employee) context.getBean("employee");
        System.out.println(e.toString());
    }
}
