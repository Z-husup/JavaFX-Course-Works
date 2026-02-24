package com.kurz.objects;

public class Request {
    int id;
    String customer;
    int customerID;
    String number;
    String estate;
    int estateID;
    String estateAddress;
    public String getEstateAddress() {
        return estateAddress;
    }
    public void setEstateAddress(String estateAddress) {
        this.estateAddress = estateAddress;
    }
    int price;
    int ownerID;
    String date;
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public int getOwnerID() {
        return ownerID;
    }
    public void setOwnerID(int ownerID) {
        this.ownerID = ownerID;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCustomer() {
        return customer;
    }
    public void setCustomer(String customer) {
        this.customer = customer;
    }
    public int getCustomerID() {
        return customerID;
    }
    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }
    public String getNumber() {
        return number;
    }
    public void setNumber(String number) {
        this.number = number;
    }
    public String getEstate() {
        return estate;
    }
    public void setEstate(String estate) {
        this.estate = estate;
    }
    public int getEstateID() {
        return estateID;
    }
    public void setEstateID(int estateID) {
        this.estateID = estateID;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public Request(int id, String customer, int customerID, String number, String estate, String estateAddress, int price, int estateID, int ownerID, String date) {
        this.id = id;
        this.customer = customer;
        this.customerID = customerID;
        this.number = number;
        this.estate = estate;
        this.estateAddress = estateAddress;
        this.price = price;
        this.estateID = estateID;
        this.ownerID = ownerID;
        this.date = date;
    }
    
}
