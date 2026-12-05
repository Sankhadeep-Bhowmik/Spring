package com.example.autowire.constructor;



public class car {
    private Specification specs;

    public car(Specification specs) {
        this.specs = specs;
    }

    public void setSpecs(Specification specs) {
        this.specs = specs;
    }

    public void display(){
        System.out.println("Details: "+specs);
    }

}
