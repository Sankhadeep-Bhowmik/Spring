package com.ioc.coupling;

public class userManager implements userDataProvider {
    public String getuser(){
        return "hello provider";
    }
}
