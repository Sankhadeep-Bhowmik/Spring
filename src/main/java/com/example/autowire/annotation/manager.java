package com.example.autowire.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class manager {
    @Autowired
    employee1 e;

    @Override
    public String toString() {
        return "manager{" +
                "e=" + e +
                '}';
    }
}
