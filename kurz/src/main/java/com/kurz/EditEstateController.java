package com.kurz;

import java.io.File;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.kurz.model.EstateModel;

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

public class EditEstateController extends SceneController{
    EstateModel estateModel = new EstateModel();
    String image1;
    String image2;

    @FXML
    private void initialize() throws SQLException{
        token = getToken();
        user = getUser(token);
        estate = getEstate();

        
        ResultSet estateSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.estate WHERE idestate = '"+getEstateID()+"';");
        estateSet.next();
        usernameLabel.setText(user.getFullname());
        typeChoiceBox.setItems(types);
        typeChoiceBox.setValue(estateSet.getString("estateType"));
        addressField.setText(estateSet.getString("estateAddress"));
        descriptionTextField.setText(estateSet.getString("estateDescription"));
        esatateNameField.setText(estateSet.getString("estateName"));
        priceField.setText(estateSet.getString("estatePrice"));
        roomsField.setText(estateSet.getString("estateRooms"));
        sizeField.setText(estateSet.getString("estateSize"));
        cityField.setText(estateSet.getString("estateCity"));
        image1Label.setText(estateSet.getString("estateImage1"));
        image2Label.setText(estateSet.getString("estateImage2"));
        imageView1.setImage(estateModel.setImageView(estateSet, "estateImage1"));
        imageView2.setImage(estateModel.setImageView(estateSet, "estateImage2"));
        if(estateSet.getString("estateStatus").equals("sold")){
            applyButton.setVisible(false); soldLabel.setVisible(true);
        }
    }
    ObservableList<String> types = FXCollections.observableArrayList("rent", "buy");

    @FXML
    void editEstate(ActionEvent event) throws IOException {
        estateModel.updateEstate(
            estate.getId(),
            esatateNameField.getText(), 
            addressField.getText(), 
            priceField.getText(), 
            sizeField.getText(), 
            typeChoiceBox.getValue(), 
            roomsField.getText(),
            cityField.getText(),
            descriptionTextField.getText(),
            "posted",
            image1Label.getText(),
            image2Label.getText()
        );
        if(user.getType().equals("user")) switchScene(event, "user-account.fxml", "LOG-IN");
        if(user.getType().equals("manager")) switchScene(event, "manager.fxml", "LOG-IN");
    }

    @FXML
    void chooseImage(ActionEvent event) throws SQLException, IOException {
         uploadImage(image1Label, imageView1);
    }
    @FXML
    void chooseImage1(ActionEvent event) throws SQLException, IOException {
         uploadImage(image2Label,imageView2);
    }

    @FXML
    void switchToLogIn(ActionEvent event) throws IOException {
        if(user.getType().equals("user")) switchScene(event, "user-account.fxml", "LOG-IN");
        if(user.getType().equals("manager")) switchScene(event, "manager.fxml", "LOG-IN");
        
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
    private Label soldLabel;

    @FXML
    private AnchorPane loginAnchorPane;

    @FXML
    private Button personalAccountButton;

    @FXML
    private TextField priceField;

    @FXML
    private TextField roomsField;

    @FXML
    private TextField sizeField;

    @FXML
    private Button applyButton;

    @FXML
    private ChoiceBox<String> typeChoiceBox;

    @FXML
    private Label usernameLabel;

    

}