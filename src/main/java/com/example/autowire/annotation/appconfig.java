package com.example.autowire.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan(basePackages = "com.example.autowire.annotation")
class appconfig{
    @Autowired
    private employee1 employee;



    @Override
    public String toString() {
        return "appconfig{" +
                "employee=" + employee +
                '}';
    }
}
