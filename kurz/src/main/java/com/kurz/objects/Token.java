package com.kurz.objects;

import java.sql.Date;

public class Token {
    String token;
    Date tokenExpirationTime;
    int userID;
    
    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }
    public Date getTokenExpirationTime() {
        return tokenExpirationTime;
    }
    public void setTokenExpirationTime(Date tokenExpirationTime) {
        this.tokenExpirationTime = tokenExpirationTime;
    }
    public int getUserID() {
        return userID;
    }
    public void setUserID(int userID) {
        this.userID = userID;
    }

    
}
