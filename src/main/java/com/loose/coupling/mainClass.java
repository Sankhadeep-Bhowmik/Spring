package com.loose.coupling;

public class mainClass {
    static void main() {
        userDetails u = new userDetails();
        userFetch u1= new userFetch(u);
        System.out.println(u1.getUserDetails());

        userManager u2= new userManager();
        userFetch u4= new userFetch(u2);
        System.out.println(u4.getUserDetails());

    }
}
