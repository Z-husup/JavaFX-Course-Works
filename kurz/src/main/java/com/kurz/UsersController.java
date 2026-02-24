package com.kurz;

import java.io.IOException;
import java.sql.SQLException;

import com.kurz.model.Manager;
import com.kurz.objects.User;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class UsersController extends SceneController{
    Manager manager = new Manager();

    @FXML
    private void initialize() throws IOException, SQLException{
        token = getToken();
        user = new User();

        manager.userTable(usersTable,iduserColumn,usernameColumn,fullnameColumn,emailColumn,typeColumn);
    }

    @FXML
    public void selectUser(MouseEvent event) throws IOException {
        user = manager.pickUser(usersTable);
        emailLabel.setText(user.getEmail());
        fullNameLabel.setText(user.getFullname());
        numberLabel.setText(user.getNumber());
        usernameLabel.setText(user.getUsername());
        userTypeLabel.setText(user.getType());
    }

    @FXML
    void deleteUser(ActionEvent event) throws SQLException {
        dataBase.query(dataBase, "DELETE FROM db_estate.user WHERE userEmail = '"+emailLabel.getText()+"';");
        manager.userTable(usersTable,iduserColumn,usernameColumn,fullnameColumn,emailColumn,typeColumn);
    }

    @FXML
    private Button backButton;

    @FXML
    private TableColumn<User, String> emailColumn;

    @FXML
    private Label emailLabel;

    @FXML
    private Label fullNameLabel;

    @FXML
    private TableColumn<User, String> fullnameColumn;

    @FXML
    private TableColumn<User, String> iduserColumn;

    @FXML
    private AnchorPane loginAnchorPane;

    @FXML
    private Label numberLabel;

    @FXML
    private TableColumn<User, String> typeColumn;

    @FXML
    private Label userTypeLabel;

    @FXML
    private TableColumn<User, String> usernameColumn;

    @FXML
    private Label usernameLabel;

    @FXML
    private TableView<User> usersTable;


    @FXML
    void switchToLogIn(ActionEvent event) throws IOException {
        switchScene(event, "manager.fxml", "");
    }

}
