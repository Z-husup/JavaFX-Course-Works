package com.kurz.objects;

public class User {
    int id;
    String username;
    String password;
    String fullname;
    String number;
    String email;
    String type;

    public User(){};
    public User(int id, String username, String password, String fullname, String number, String email, String type) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullname = fullname;
        this.number = number;
        this.email = email;
        this.type = type;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getFullname() {
        return fullname;
    }
    public void setFullname(String fullname) {
        this.fullname = fullname;
    }
    public String getNumber() {
        return number;
    }
    public void setNumber(String number) {
        this.number = number;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
