package com.kurz;

import java.io.IOException;
import java.sql.SQLException;

import com.kurz.model.UserAccount;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Spinner;
import javafx.scene.layout.AnchorPane;

public class ManagerAccountController extends SceneController{
    UserAccount userModel = new UserAccount();
    @FXML
    private void initialize() throws SQLException{
        token = getToken();
        user = getUser(token);
        

        emailLabel.setText(user.getEmail());
        fullNameLabel.setText(user.getFullname());
        numberLabel.setText(user.getNumber());
        usernameLabel.setText(user.getUsername());
    }
    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button backButton;

    @FXML
    private Label emailLabel;

    @FXML
    private Label fullNameLabel;

    @FXML
    private Label monthLabel;

    @FXML
    private Label numberLabel;

    @FXML
    private Spinner<?> rentMonth;

    @FXML
    private ScrollPane scrollPane;

    @FXML
    private Label userTypeLabel;

    @FXML
    private Label usernameLabel;

    @FXML
    void switchToLogIn(ActionEvent event) throws IOException {
        switchScene(event, "manager.fxml", token);
    }

}
