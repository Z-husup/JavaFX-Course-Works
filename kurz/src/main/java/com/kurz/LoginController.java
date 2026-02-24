package com.kurz;

import java.io.IOException;
import java.sql.SQLException;

import com.kurz.model.Login;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

public class LoginController extends SceneController{
    Login login = new Login();

    @FXML
    private void initialize() throws SQLException{
        token = getToken();
    }
    
    
    @FXML
    private void switchToManagerMenu(ActionEvent event) throws IOException, SQLException {
        if(login.checkPassword(usernameField.getText(), passwordField.getText()).equals("manager")){
            switchScene(event,  "manager.fxml", "");
        }
        if(login.checkPassword(usernameField.getText(), passwordField.getText()).equals("user")){
            switchScene(event,  "user.fxml", "");
        }
        if(login.checkPassword(usernameField.getText(), passwordField.getText()).equals("realtor")){
            switchScene(event,  "realtor-account.fxml", "");
        }
        else wrongLabel.setVisible(true); wrongLabel.setText("email or password is wrong");;
    }
    
    @FXML
    private void switchToRegistration(ActionEvent event) throws IOException {
        switchScene(event,  "registration.fxml", "LOG-IN");
    }

    @FXML
    private AnchorPane loginAnchorPane;

    @FXML
    private Button loginButton;

    @FXML
    private ImageView loginImage;

    @FXML
    private Label wrongLabel;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button registrationButton;

    @FXML
    private TextField usernameField;

}