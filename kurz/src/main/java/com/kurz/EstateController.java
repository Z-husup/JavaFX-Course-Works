package com.kurz;

import java.io.IOException;
import java.net.MalformedURLException;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.kurz.model.EstateModel;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class EstateController extends SceneController {
    EstateModel estateModel = new EstateModel();

    @FXML
    private void initialize() throws SQLException, MalformedURLException{
        token = getToken();
        user = getUser(token);
        estate = getEstate();

        
        ResultSet estateSet = dataBase.resultSetQuery(dataBase, "SELECT * FROM db_estate.estate WHERE idestate = '"+getEstateID()+"';");
        estateSet.next();
        addressLabel.setText(estateSet.getString("estateAddress"));
        descriptionTextField.setText(estateSet.getString("estateDescription"));
        estateNameLabel.setText(estateSet.getString("estateName"));
        priceLabel.setText(estateSet.getString("estatePrice") + " som");
        roomsLabel.setText(estateSet.getString("estateRooms"));
        typeLabel.setText(estateSet.getString("estateType"));
        sizeLabel.setText(estateSet.getString("estateSize"));
        cityLabel.setText(estateSet.getString("estateCity"));
        owner = getOwner(estateSet.getString("estateOwnerID"));
        postedDateLabel.setText(estateSet.getString("estatePostedDate"));;
        numberLabel.setText(owner.getNumber());
        imageView1.setImage(estateModel.setImageView(estateSet, "estateImage1"));
        imageView2.setImage(estateModel.setImageView(estateSet, "estateImage2"));
        WebEngine webEngine = webView.getEngine();
        webEngine.load("https://2gis.kg/"+estateSet.getString("estateAddress")+"?m=74.60821%2C42.864286%2F12.93");
        webView.setZoom(0.70);
    }

    @FXML
    private void buy(ActionEvent event) throws SQLException, IOException{
        dataBase.query(dataBase,
            "INSERT INTO db_estate.request (customer, customerID, number, estate, estateAddress, price, estateOwnerID, status, estateID, ownerID)"+
            " VALUES ('"+user.getFullname()+"', '"+user.getId()+"', '"+user.getNumber()+"', '"+estate.getName()+"', '"+estate.getAddress()+"', '"+estate.getPrice()+"', '"+estate.getOwnerID()+"', 'requested', '"+estate.getId()+"', '"+estate.getOwnerID()+"'); ");
        switchScene(event, "user.fxml", "");
        if(realtorCheckBox.isSelected()){
            dataBase.query(dataBase,
            "INSERT INTO db_estate.realtor_request (customer, customerID, number, estate, estateAddress, price, estateOwnerID, status, estateID, ownerID)"+
            " VALUES ('"+user.getFullname()+"', '"+user.getId()+"', '"+user.getNumber()+"', '"+estate.getName()+"', '"+estate.getAddress()+"', '"+(estate.getPrice()*0.05)+"', '"+estate.getOwnerID()+"', 'requested', '"+estate.getId()+"', '"+estate.getOwnerID()+"'); ");}
        switchScene(event, "user.fxml", "");
        
    }

    @FXML
    private void realtorOn(ActionEvent event){
        realtorLabel.setVisible(true);
    }
    
    @FXML
    private Label realtorLabel;

    @FXML
    private Label addressLabel;

    @FXML
    private Button backButton;

    @FXML
    private TextArea descriptionTextField;

    @FXML
    private Label estateNameLabel;

    @FXML
    private Label cityLabel;
    @FXML
    private Label numberLabel;

    @FXML
    private ImageView imageView1;

    @FXML
    private ImageView imageView2;

    
    @FXML
    private WebView webView;

    @FXML
    private AnchorPane loginAnchorPane;

    @FXML
    private Label monthLabel;

    @FXML
    private Button personalAccountButton;

    @FXML
    private Label postedDateLabel;

    @FXML
    private Label priceLabel;

    @FXML
    private CheckBox realtorCheckBox;

    @FXML
    private Label roomsLabel;

    @FXML
    private Label sizeLabel;

    @FXML
    private Label typeLabel;

    @FXML
    private Label usernameLabel;

    @FXML
    void switchToUser(ActionEvent event) throws IOException {
        switchScene(event, "user.fxml", "");
    }

}
