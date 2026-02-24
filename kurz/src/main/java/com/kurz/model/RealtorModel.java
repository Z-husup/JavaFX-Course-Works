package com.kurz.model;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.kurz.database.DataBase;
import com.kurz.objects.Estate;
import com.kurz.objects.Report;
import com.kurz.objects.Request;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class RealtorModel {
    static DataBase dataBase = new DataBase();


    public void requestTable(
            int userID,
            TableView<Request> table,
            TableColumn<Request, String> customerColumn,
            TableColumn<Request, String> estateColumn,
            TableColumn<Request, String> addressColumn,
            TableColumn<Request, String> phoneColumn
    ) throws SQLException{
        ResultSet requestSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.realtor_request;");
        ArrayList<Request> requestList = new ArrayList<>();
        while (requestSet.next()) {
                requestList.add( new Request(
                        requestSet.getInt("idrequest"),
                        requestSet.getString("customer"),
                        requestSet.getInt("customerID"),
                        requestSet.getString("number"),
                        requestSet.getString("estate"),
                        requestSet.getString("estateAddress"),
                        requestSet.getInt("price"),
                        requestSet.getInt("estateID"),
                        requestSet.getInt("ownerID"),
                        requestSet.getString("date")
                ));
        }
        customerColumn.setCellValueFactory(new PropertyValueFactory<Request,String>("customer"));
        estateColumn.setCellValueFactory(new PropertyValueFactory<Request,String>("estate"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<Request,String>("estateAddress"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<Request,String>("number"));
        table.setItems(FXCollections.observableArrayList(requestList));
    }

    public void reportTable(
        int userID, 
        TableView<Report> table,
        TableColumn<Report, String> estateNameColumn,
        TableColumn<Report, String> customerColumn,
        TableColumn<Report, String> priceColumn,
        TableColumn<Report, String> dateColumn
        ) throws SQLException{
        ResultSet reportSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.report;");
        ArrayList<Report> reportList = new ArrayList<>();
        while (reportSet.next()) {
            if(reportSet.getInt("owner")==userID)
             reportList.add( new Report(
                    reportSet.getInt("idreport"),
                    reportSet.getString("estate"),
                    reportSet.getString("customer"),
                    reportSet.getString("owner"),
                    (Integer.parseInt(reportSet.getString("price"))*0.05)+"",
                    reportSet.getString("date")
                    ));
        }
        estateNameColumn.setCellValueFactory(new PropertyValueFactory<Report,String>("estate"));
        customerColumn.setCellValueFactory(new PropertyValueFactory<Report,String>("customer"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<Report,String>("price"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<Report,String>("date"));
        table.setItems(FXCollections.observableArrayList(reportList));
    }

    public void estateTable(
            int userID,
            TableView<Estate> estatesTable,
            TableColumn<Estate, String> estateNameColumn,
            TableColumn<Estate, String> estateTypeColumn,
            TableColumn<Estate, Integer> estateSizeColumn,
            TableColumn<Estate, Integer> estateRoomsColumn,
            TableColumn<Estate, Integer> estatePriceColumn,
            TableColumn<Estate, String> addressColumn,
            TableColumn<Estate, String> cityColumn
    ) throws SQLException {
        ResultSet estateSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.estate;");
        ArrayList<Estate> estatesList = new ArrayList<>();
        while (estateSet.next()) {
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
        estateNameColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("estateName"));
        estateTypeColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("estateType"));
        estateSizeColumn.setCellValueFactory(new PropertyValueFactory<Estate,Integer>("estateSize"));
        estateRoomsColumn.setCellValueFactory(new PropertyValueFactory<Estate,Integer>("estateRooms"));
        estatePriceColumn.setCellValueFactory(new PropertyValueFactory<Estate,Integer>("estatePrice"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("estateAddress"));
        cityColumn.setCellValueFactory(new PropertyValueFactory<Estate,String>("estateCity"));
        estatesTable.setItems(FXCollections.observableArrayList(estatesList));
    }

    public Request pickRequest(TableView table) throws IOException{
        Request request = (Request) table.getSelectionModel().getSelectedItem();
        return request;
    }
    public Estate pickEstate(TableView table) throws IOException{
        Estate request = (Estate) table.getSelectionModel().getSelectedItem();
        return request;
    }
}
