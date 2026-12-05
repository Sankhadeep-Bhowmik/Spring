package com.example.componentscan.annotation;
import com.example.componentscan.employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    static void main(String[] args) {
        ApplicationContext context= new AnnotationConfigApplicationContext(appconfig.class);

        employee1 e = (employee1) context.getBean("employee1");
        System.out.println(e.toString());
    }
}
