package com.kurz.model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.kurz.database.DataBase;
import com.kurz.objects.Report;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class ReportModel {
    DataBase dataBase = new DataBase();

    public void reportTable(
        TableView<Report> table,
        TableColumn<Report, String> idColumn,
        TableColumn<Report, String> estateNameColumn,
        TableColumn<Report, String> customerColumn,
        TableColumn<Report, String> ownerColumn,
        TableColumn<Report, String> priceColumn,
        TableColumn<Report, String> dateColumn
        ) throws SQLException{
        ResultSet reportSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.report;");
        ArrayList<Report> reportList = new ArrayList<>();
        while (reportSet.next()) {
             reportList.add( new Report(
                    reportSet.getInt("idreport"),
                    reportSet.getString("estate"),
                    reportSet.getString("customer"),
                    reportSet.getString("owner"),
                    reportSet.getString("price"),
                    reportSet.getString("date")
                    ));
        }
        idColumn.setCellValueFactory(new PropertyValueFactory<Report,String>("id"));
        estateNameColumn.setCellValueFactory(new PropertyValueFactory<Report,String>("estate"));
        customerColumn.setCellValueFactory(new PropertyValueFactory<Report,String>("customer"));
        ownerColumn.setCellValueFactory(new PropertyValueFactory<Report,String>("owner"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<Report,String>("price"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<Report,String>("date"));
        table.setItems(FXCollections.observableArrayList(reportList));
    }
}
