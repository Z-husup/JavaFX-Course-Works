package com.kurz.model;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.kurz.database.DataBase;
import com.kurz.objects.Estate;
import com.kurz.objects.User;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class Manager {
    static DataBase dataBase = new DataBase();

    public void estateTable(
        TableView<Estate> estatesTable,
        TableColumn<Estate, String> estateNameColumn,
        TableColumn<Estate, String> cityColumn,
        TableColumn<Estate, String> addressColumn,
        TableColumn<Estate, Integer> roomsColumn,
        TableColumn<Estate, Integer> sizeColumn,
        TableColumn<Estate, Integer> priceColumn,
        TableColumn<Estate, String> typeColumn
        ) throws SQLException{
        ResultSet estateSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.estate;");
        ArrayList<Estate> estatesList = new ArrayList<>();
        while (estateSet.next()) {
            if(!estateSet.getString("estateStatus").equals("sold"))
                estatesList.add(new Estate(
                    estateSet.getInt("idestate"),
                    estateSet.getString("estateName"),
                    estateSet.getString("estateAddress"),
                    estateSet.getInt("estatePrice"), 
                    estateSet.getInt("estateSize"),
                    estateSet.getString("estateType"), 
                    estateSet.getInt("estateRooms"),
                    estateSet.getString("estateCity"),
                    estateSet.getString("estateStatus"),
                    estateSet.getString("estateImage1"),
                    estateSet.getString("estateImage2"),
                    estateSet.getInt("estateOwnerID") ));
        }
        estateNameColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("name"));
        cityColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("city"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("address"));
        roomsColumn.setCellValueFactory(new PropertyValueFactory<Estate,Integer>("rooms"));
        sizeColumn.setCellValueFactory(new PropertyValueFactory<Estate,Integer>("size"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<Estate,Integer>("price"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("type"));
        estatesTable.setItems(FXCollections.observableArrayList(estatesList));
    }

    public void filteredEstateTable(
        String words,
        String city,
        String buyRent,
        String rooms,
        String sizeMore,
        String sizeLess,
        TableView<Estate> estatesTable,
        TableColumn<Estate, String> estateNameColumn,
        TableColumn<Estate, String> cityColumn,
        TableColumn<Estate, String> addressColumn,
        TableColumn<Estate, Integer> roomsColumn,
        TableColumn<Estate, Integer> sizeColumn,
        TableColumn<Estate, Integer> priceColumn,
        TableColumn<Estate, String> typeColumn
        ) throws SQLException{
        ResultSet estateSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.estate;");
        ArrayList<Estate> estatesList = new ArrayList<>();
        while (estateSet.next()) {
            if(
                estateSet.getString("estateName").contains(words) && 
                estateSet.getString("estateCity").contains(city) &&
                estateSet.getInt("estateSize")>Integer.parseInt(sizeMore) && 
                estateSet.getInt("estateSize")<Integer.parseInt(sizeLess) &&
                estateSet.getString("estateRooms").equals(rooms) && 
                estateSet.getString("estateType").equals(buyRent) &&
                !estateSet.getString("estateStatus").equals("sold")
            ){
                estatesList.add(new Estate(
                    estateSet.getInt("idestate"),
                    estateSet.getString("estateName"),
                    estateSet.getString("estateAddress"),
                    estateSet.getInt("estatePrice"), 
                    estateSet.getInt("estateSize"),
                    estateSet.getString("estateType"), 
                    estateSet.getInt("estateRooms"),
                    estateSet.getString("estateCity"),
                    estateSet.getString("estateStatus"),
                    estateSet.getString("estateImage1"),
                    estateSet.getString("estateImage2"),
                    estateSet.getInt("estateOwnerID") ));
            }
        }
        estateNameColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("name"));
        cityColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("city"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("address"));
        roomsColumn.setCellValueFactory(new PropertyValueFactory<Estate,Integer>("rooms"));
        sizeColumn.setCellValueFactory(new PropertyValueFactory<Estate,Integer>("size"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<Estate,Integer>("price"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("type"));
        estatesTable.setItems(FXCollections.observableArrayList(estatesList));
    }

    public void userTable(
        TableView<User> userTable,
        TableColumn<User, String> iduserColumn,
        TableColumn<User, String> usernameColumn,
        TableColumn<User, String> fullnameColumn,
        TableColumn<User, String> emailColumn,
        TableColumn<User, String> typeColumn
        ) throws SQLException{
        ResultSet userSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.user;");
        ArrayList<User> userList = new ArrayList<>();
        while (userSet.next()) {
                userList.add( new User(
                    userSet.getInt("iduser"),
                    userSet.getString("userName"),
                    userSet.getString("userPassword"),
                    userSet.getString("userFullName"),
                    userSet.getString("userNumber" ),
                    userSet.getString("userEmail" ),
                    userSet.getString("userType" ) ));
        }
        iduserColumn.setCellValueFactory(new PropertyValueFactory<User,String>("id"));
        usernameColumn.setCellValueFactory(new PropertyValueFactory<User,String>("username"));
        fullnameColumn.setCellValueFactory(new PropertyValueFactory<User,String>("fullname"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<User,String>("email"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<User,String>("type"));
        userTable.setItems(FXCollections.observableArrayList(userList));
    }

    public Estate pickEstate( TableView table) throws IOException{
        Estate estate = (Estate) table.getSelectionModel().getSelectedItem();
        return estate;
        }
    public User pickUser( TableView table) throws IOException{
        User user = (User) table.getSelectionModel().getSelectedItem();
        return user;
        }


    
    
}
