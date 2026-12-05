package com.example.autowire.name;

import com.example.autowire.name.Specification;

public class car {
    private Specification specs;

    public void setSpecs(Specification specs) {
        this.specs = specs;
    }

    void display(){
        System.out.println("Details: "+specs);
    }

}
