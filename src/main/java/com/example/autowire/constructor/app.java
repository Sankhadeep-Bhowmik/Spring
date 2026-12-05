package com.example.autowire.constructor;

import com.example.autowire.constructor.car;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class app {
    static void main() {
        ApplicationContext context = new ClassPathXmlApplicationContext("autowireByConstructor.xml");
        car myCar= (car) context.getBean("myCar");
        myCar.display();
    }
}
