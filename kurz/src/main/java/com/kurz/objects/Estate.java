package com.kurz.objects;

import java.sql.Date;

public class Estate {
    int id;
    String name;
    String address;
    int price;
    int stars;
    int pricerID;
    int ownerID;
    int size;
    String info;
    String type;
    int rooms;
    String city;
    Date date;
    String description;
    String status;
    String image1;
    String image2;
    
    public String getImage1() {
        return image1;
    }
    public void setImage1(String image1) {
        this.image1 = image1;
    }
    public String getImage2() {
        return image2;
    }
    public void setImage2(String image2) {
        this.image2 = image2;
    }
    public Estate(int id, String name, String address, int price, int size, String type, int rooms, String city,String status,String image1,String image2, int ownerID) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.price = price;
        this.size = size;
        this.type = type;
        this.rooms = rooms;
        this.city = city;
        this.status = status;
        this.image1 = image1;
        this.image2 = image2;
        this.ownerID = ownerID;
    }
    public Estate() {
        
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public int getStars() {
        return stars;
    }
    public void setStars(int stars) {
        this.stars = stars;
    }
    public int getOwnerID() {
        return ownerID;
    }
    public void setOwnerID(int ownerID) {
        this.ownerID = ownerID;
    }
    public int getSize() {
        return size;
    }
    public void setSize(int size) {
        this.size = size;
    }
    public String getInfo() {
        return info;
    }
    public void setInfo(String info) {
        this.info = info;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public int getRooms() {
        return rooms;
    }
    public void setRooms(int rooms) {
        this.rooms = rooms;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setImage2(int int1) {
    }
}
