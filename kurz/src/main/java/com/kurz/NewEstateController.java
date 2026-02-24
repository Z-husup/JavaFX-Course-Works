package com.kurz;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import com.kurz.model.EstateModel;
import com.kurz.objects.Estate;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

public class NewEstateController extends SceneController{
    EstateModel estateModel = new EstateModel();
    Estate estate;
    Calendar c = Calendar.getInstance();
    String image1;
    String image2;
    @FXML
    private void initialize() throws SQLException{
        token = getToken();
        user = getUser(token);
        estate = getEstate();
        usernameLabel.setText(user.getFullname());
        typeChoiceBox.setValue("buy");
        typeChoiceBox.setItems(types);
    }
    ObservableList<String> types = FXCollections.observableArrayList("rent", "buy");

    @FXML
    void createEstate(ActionEvent event) throws IOException {
        estateModel.insertEstate(
            esatateNameField.getText(), 
            addressField.getText(), 
            priceField.getText(), 
            user.getId(), 
            sizeField.getText(), 
            typeChoiceBox.getValue(), 
            roomsField.getText(),
            cityField.getText(), 
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(c.getTime()).toString(), 
            descriptionTextField.getText(), 
            "posted",
            image1Label.getText(),
            image2Label.getText()
        );
        switchScene(event, "user.fxml", "LOG-IN");
    }


    @FXML
    void chooseImage(ActionEvent event) throws SQLException, IOException {
         uploadImage(image1Label, imageView1);
    }
    @FXML
    void chooseImage1(ActionEvent event) throws SQLException, IOException {
         uploadImage(image2Label, imageView2);
    }

    @FXML
    void switchToLogIn(ActionEvent event) throws IOException {
        switchScene(event, "user.fxml", "LOG-IN");
    }


    @FXML
    private ImageView imageView1;
    
    @FXML
    private ImageView imageView2;
    
    @FXML
    private Label image1Label;

    @FXML
    private Label image2Label;
    
    @FXML
    private TextField addressField;

    @FXML
    private TextField cityField;

    @FXML
    private Button backButton;

    @FXML
    private TextArea descriptionTextField;

    @FXML
    private TextField esatateNameField;

    @FXML
    private Label estateModelNameLabel;

    @FXML
    private AnchorPane loginAnchorPane;

    @FXML
    private Label monthLabel;

    @FXML
    private Button personalAccountButton;

    @FXML
    private TextField priceField;

    @FXML
    private TextField roomsField;

    @FXML
    private TextField sizeField;

    @FXML
    private Button toSellButton;

    @FXML
    private ChoiceBox<String> typeChoiceBox;

    @FXML
    private Label usernameLabel;

    

}
