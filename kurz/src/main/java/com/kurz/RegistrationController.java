package com.kurz;

import java.io.IOException;
import java.sql.SQLException;

import com.kurz.model.Registration;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class RegistrationController extends SceneController {
    Registration registration = new Registration();

    ObservableList<String> roles = FXCollections.observableArrayList("user","manager","realtor");

    @FXML
    private void initialize() {
        jobtitleChoiceBox.setValue("user");
        jobtitleChoiceBox.setItems(roles);
    }

    @FXML
    private void submit(ActionEvent event) throws IOException, SQLException {
        if (!emailField.getText().contains("@")){
            exceptionLabel.setText("incorrect email form");
        }
        if (!passwordField.getText().equals(passwordRepeatField.getText())){
            exceptionLabel.setText("passwords not matching");
        }
        else if (registration.createUser(exceptionLabel,usernameField.getText(),emailField.getText(),passwordField.getText(),fullnameField.getText(),jobtitleChoiceBox.getValue(),phoneField.getText()))
            switchScene(event,  "login.fxml", "LOG-IN");
    }

    @FXML
    private void switchToLogIn(ActionEvent event) throws IOException {
        switchScene(event,  "login.fxml", "LOG-IN");
    }

    @FXML
    private TextField emailField;

    @FXML
    private TextField fullnameField;

    @FXML
    private Label exceptionLabel;

    @FXML
    private ChoiceBox<String> jobtitleChoiceBox;

    @FXML
    private AnchorPane loginAnchorPane;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField passwordRepeatField;

    @FXML
    private TextField phoneField;

    @FXML
    private Button submitButton;

    @FXML
    private TextField usernameField;

}
