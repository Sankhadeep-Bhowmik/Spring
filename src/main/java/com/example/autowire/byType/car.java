package com.example.autowire.byType;

import com.example.autowire.byType.Specification;

public class car {
    private Specification specs;

    public void setSpecs(Specification specs) {
        this.specs = specs;
    }

    public void display(){
        System.out.println("Details: "+specs);
    }

}
