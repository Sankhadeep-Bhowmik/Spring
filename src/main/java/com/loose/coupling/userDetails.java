package com.loose.coupling;

public class userDetails implements userDataProvider {

    @Override
    public String getuser() {
        return "User Details";
    }
}
