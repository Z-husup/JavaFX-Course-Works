package com.kurz.model;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.kurz.database.DataBase;

import javafx.scene.control.Label;

public class Registration {
    static DataBase dataBase = new DataBase();
    
    public Boolean createUser(
        Label exceptionLabel,
        String username, String email, String password, String fullname, String jobTitle, String phone) throws SQLException{
            ResultSet estateSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.user;");
            Boolean b = true;
            while (estateSet.next()) {
                if(estateSet.getString("userName").equals(username)){
                    exceptionLabel.setText("username already exists");
                    b = false;}
                if(estateSet.getString("userEmail").equals(email)){
                    exceptionLabel.setText("email already exists");
                    b = false;}
            }
            if(b) {try {
            dataBase.query(dataBase, 
                "INSERT INTO db_estate.user (userName, userPassword, userFullName, userNumber, userEmail, userType)"+
                                    " VALUES ('"+username+"', '"+password+"', '"+fullname+"', '"+phone+"', '"+email+"', '"+jobTitle+"'); "
                );
            } catch (SQLException e) {
            e.printStackTrace();
            }}
            return b;
        }
    }
