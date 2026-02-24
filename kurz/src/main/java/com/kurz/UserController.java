package com.kurz;

import java.io.IOException;
import java.sql.SQLException;

import com.kurz.model.UserModel;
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

public class UserController extends SceneController{
    UserModel userModel = new UserModel();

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
        estate = userModel.pickEstate(estatesTable);
        setEstateID(event, estate, "estate.fxml");
    }

    @FXML
    public void resetTable(ActionEvent event) throws SQLException  {
        new UserModel().estateTable(
            user.getId(), 
            estatesTable, 
            estateNameColumn, 
            cityColumn, 
            addressColumn, 
            roomsColumn, 
            sizeColumn, 
            priceColumn, 
            typeColumn);
    }

    @FXML
    public void search() throws IOException, SQLException {
        new UserModel().filteredEstateTable(
            user.getId(),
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
    private void switchToPersonalAccount(ActionEvent event) throws IOException {
        switchScene(event,  "user-account.fxml", "Personal Account");
    }

    @FXML
    private void switchToNewEstate(ActionEvent event) throws IOException {
        switchScene(event,  "new-estate.fxml", "New Estate");
    }

    @FXML
    private void switchToLogIn(ActionEvent event) throws IOException {
        switchScene(event,  "login.fxml", "LOG-IN");
    }

    @FXML
    private void switchToEstate(ActionEvent event) throws IOException {
        switchScene(event, "estate.fxml", "");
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