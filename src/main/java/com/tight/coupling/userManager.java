package com.tight.coupling;

public class userManager {
    private userDetails u= new userDetails();
    public String manage(){
        return u.getuser()+"fetched";
    }
}
