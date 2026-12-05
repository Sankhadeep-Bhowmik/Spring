package com.JavaAnnotation;



import com.example.appconfig.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;



public class app {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        Alien obj1 = context.getBean(Alien.class);
        obj1.setAge(20);
        System.out.println(obj1.getAge());
        obj1.code();


    }
}
