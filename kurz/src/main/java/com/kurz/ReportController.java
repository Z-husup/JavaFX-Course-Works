package com.kurz;

import java.io.IOException;
import java.sql.SQLException;

import com.kurz.model.ReportModel;
import com.kurz.objects.Report;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ReportController extends SceneController {
    ReportModel reportModel = new ReportModel();

    @FXML
    void initialize() throws SQLException {
        reportModel.reportTable(
            reportTable,
            idColumn,
            estateNameColumn, 
            customerColumn, 
            ownerColumn,
            priceColumn, 
            dateColumn
            );
    }
    @FXML
    private TableColumn<Report, String> customerColumn;

    @FXML
    private TableColumn<Report, String> dateColumn;

    @FXML
    private TableColumn<Report, String> estateNameColumn;

    @FXML
    private TableColumn<Report, String> idColumn;

    @FXML
    private TableColumn<Report, String> ownerColumn;

    @FXML
    private TableColumn<Report, String> priceColumn;

    @FXML
    private TableView<Report> reportTable;

    @FXML
    private Button resetTableButton;

    @FXML
    private ScrollPane scrollPane;


    @FXML
    void switchToLogIn(ActionEvent event) throws IOException {
        switchScene(event, "manager.fxml", token);
    }

}
