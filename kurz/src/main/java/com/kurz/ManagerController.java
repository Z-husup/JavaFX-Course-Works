package com.kurz;

import java.io.IOException;
import java.sql.SQLException;

import com.kurz.model.Manager;
import com.kurz.objects.Estate;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class ManagerController extends SceneController{
    Manager manager = new Manager();

    @FXML
    private void initialize() throws SQLException, IOException{
        token = getToken();
        user = getUser(token);
        usernameLabel.setText(user.getFullname());
        rentBuyChoiceBox.setValue("buy");
        rentBuyChoiceBox.setItems(types);
        resetTable(null);
        WebEngine webEngine = webView.getEngine();
        webEngine.load("https://2gis.kg/bishkek?m=74.60821%2C42.864286%2F12.93");
        webView.setZoom(0.70);
    }

    @FXML
    public void selectEstate(MouseEvent event) throws IOException {
        estate = manager.pickEstate( estatesTable);
        setEstateID(event, estate, "edit-estate.fxml");
    }

    @FXML
    public void resetTable(ActionEvent event) throws SQLException  {
        new Manager().estateTable( estatesTable, estateNameColumn, cityColumn, addressColumn, roomsColumn, sizeColumn, priceColumn, typeColumn);
    }

    @FXML
    public void search() throws IOException, SQLException {
        new Manager().filteredEstateTable(
            keywordsTextField.getText(), 
            cityField.getText(),
            rentBuyChoiceBox.getValue(), 
            roomsField.getText(), 
            sizeMoreThan.getText(),
            sizeLessThan.getText(),
            estatesTable, estateNameColumn, cityColumn, addressColumn, roomsColumn, sizeColumn, priceColumn, typeColumn);
            resetTableButton.setVisible(true);
    }

    @FXML
    private void switchToUsers(ActionEvent event) throws IOException {
        switchScene(event,  "users.fxml", "Users");
    }

    @FXML
    private void switchToReports(ActionEvent event) throws IOException {
        switchScene(event,  "reports.fxml", "Reports");
    }

    @FXML
    private void switchToPersonalAccount(ActionEvent event) throws IOException {
        switchScene(event,  "manager-account.fxml", "Personal Account");
    }

    @FXML
    private void switchToLogIn(ActionEvent event) throws IOException {
        switchScene(event,  "login.fxml", "LOG-IN");
    }

    @FXML
    private WebView webView;
    @FXML
    private TableColumn<Estate, String> addressColumn;

    @FXML
    private TableColumn<Estate, String> cityColumn;

    @FXML
    private TextField cityField;
    @FXML
    private ComboBox<String> rentBuyChoiceBox;
    ObservableList<String> types = FXCollections.observableArrayList("rent", "buy");
    
    @FXML
    private TableColumn<Estate, String> estateNameColumn;

    @FXML
    private TableView<Estate> estatesTable;

    @FXML
    private TextArea keywordsTextField;

    @FXML
    private Button resetTableButton;

    @FXML
    private AnchorPane loginAnchorPane;

    @FXML
    private TableColumn<Estate, Integer> roomsColumn;

    @FXML
    private TextField roomsField;

    @FXML
    private Button searchButton;

    @FXML
    private TableColumn<Estate, Integer> sizeColumn;

    @FXML
    private TextField sizeLessThan;

    @FXML
    private TextField sizeMoreThan;
    @FXML
    private TableColumn<Estate, Integer> priceColumn;

    @FXML
    private TableColumn<Estate, String> typeColumn;

    @FXML
    private Label usernameLabel;

}