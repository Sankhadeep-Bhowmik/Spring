package com.example.appconfig;

import com.JavaAnnotation.Alien;
import com.JavaAnnotation.Computer;
import com.JavaAnnotation.Desktop;
import com.JavaAnnotation.Laptop;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;




@Configuration
@ComponentScan("com.JavaAnnotation")
public class AppConfig {



//    @Bean
//    public Alien alien(Computer com) {
//        Alien obj= new Alien();
//        obj.setAge(25);
//        obj.setCom(com);
//        return obj;
//
//    }
//    //	@Bean(name = {"Beast","desktop","com1"})
//
//    @Bean
//    //@Scope("prototype")
//    public Desktop desktop() {
//        return new Desktop();
//    }


}








