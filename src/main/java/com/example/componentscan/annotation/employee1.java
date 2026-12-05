package com.example.componentscan.annotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component //this is our bean now
public class employee1 {

    @Value("1")
    private int empId;
    @Value("1")
    private String fName;
    @Value("1")
    private String lName;
    @Value("1")
    private double salary;

//    public int getEmpId() {
//        return empId;
//    }
//
//    public String getfName() {
//        return fName;
//    }
//
//    public String getlName() {
//        return lName;
//    }
//
//    public double getSalary() {
//        return salary;
//    }
//
//    public void setEmpId(int empId) {
//        this.empId = empId;
//    }
//
//    public void setfName(String fName) {
//        this.fName = fName;
//    }
//
//    public void setlName(String lName) {
//        this.lName = lName;
//    }
//
//    public void setSalary(double salary) {
//        this.salary = salary;
//    }

    @Override
    public String toString() {
        return "employee{" +
                "empId=" + empId +
                ", fName='" + fName + '\'' +
                ", lName='" + lName + '\'' +
                ", salary=" + salary +
                '}';
    }
}
