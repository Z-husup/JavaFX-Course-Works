package com.kurz.objects;

public class Transaction {
    
    int id;
    String customer;
    int customerID;
    String number;
    String estate;
    String estateAddress;
    String price;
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
    public String getEstateID() {
        return estateAddress;
    }
    public void setEstateID(int estateID) {
        this.estateAddress = estateAddress;
    }
    public String getPrice() {
        return price;
    }
    public void setPrice(String price) {
        this.price = price;
    }
    public Transaction(int id, String customer, int customerID, String number, String estate, String estateAddress, String price) {
        this.id = id;
        this.customer = customer;
        this.customerID = customerID;
        this.number = number;
        this.estate = estate;
        this.estateAddress = estateAddress;
        this.price = price;
    }
}
