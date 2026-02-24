package com.kurz.objects;

public class Report {
    int id;
    String estate;
    String customer;
    String owner;
    String price;
    String date;
    
    public Report(int id, String estate, String customer, String owner, String price, String date) {
        this.id = id;
        this.estate = estate;
        this.customer = customer;
        this.owner = owner;
        this.price = price;
        this.date = date;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getEstate() {
        return estate;
    }
    public void setEstate(String estate) {
        this.estate = estate;
    }
    public String getCustomer() {
        return customer;
    }
    public void setCustomer(String customer) {
        this.customer = customer;
    }
    public String getOwner() {
        return owner;
    }
    public void setOwner(String owner) {
        this.owner = owner;
    }
    public String getPrice() {
        return price;
    }
    public void setPrice(String price) {
        this.price = price;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }

    
}
