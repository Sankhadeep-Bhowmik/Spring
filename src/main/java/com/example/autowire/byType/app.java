package com.example.autowire.byType;

import com.example.autowire.byType.car;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class app {
    static void main() {
        ApplicationContext context = new ClassPathXmlApplicationContext("autowireByType.xml");
        car myCar= (car) context.getBean("myCar");
        myCar.display();
    }
}
