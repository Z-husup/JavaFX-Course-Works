package com.kurz.model;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.kurz.database.DataBase;
import com.kurz.objects.Estate;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class UserModel {
    static DataBase dataBase = new DataBase();

    public void estateTable(
        int userID,
        TableView<Estate> estatesTable,
        TableColumn<Estate, String> estateNameColumn,
        TableColumn<Estate, String> cityColumn,
        TableColumn<Estate, String> addressColumn,
        TableColumn<Estate, Integer> roomsColumn,
        TableColumn<Estate, Integer> sizeColumn,
        TableColumn<Estate, Integer> priceColumn,
        TableColumn<Estate, String> typeColumn
        ) throws SQLException{
        ResultSet estateSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.estate WHERE NOT estateOwnerID = '"+userID+"';");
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
        estatesTable.setItems(FXCollections.observableArrayList(estatesList));
    }

    public void filteredEstateTable(
        int userID,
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
        ResultSet estateSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.estate  WHERE NOT estateOwnerID = '"+userID+"';");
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
        estatesTable.setItems(FXCollections.observableArrayList(estatesList));
    }

    public Estate pickEstate( TableView table) throws IOException{
        Estate estate = (Estate) table.getSelectionModel().getSelectedItem();
        return estate;
        }

    
    
}
