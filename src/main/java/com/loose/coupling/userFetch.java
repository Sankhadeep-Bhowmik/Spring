package com.loose.coupling;

public class userFetch {
    userDataProvider u;
    public userFetch(userDataProvider u) {
        this.u=u;
    }
    String getUserDetails(){
        return u.getuser();
    }
}
