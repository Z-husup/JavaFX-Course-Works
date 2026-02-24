package com.kurz;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import com.kurz.model.UserAccount;
import com.kurz.objects.Estate;
import com.kurz.objects.Report;
import com.kurz.objects.Request;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class UserAccountController extends SceneController{
    UserAccount userModel = new UserAccount();
    Request request;
    @FXML
    private void initialize() throws SQLException{
        token = getToken();
        user = getUser(token);
        estate = getEstate();
        

        emailLabel.setText(user.getEmail());
        fullNameLabel.setText(user.getFullname());
        numberLabel.setText(user.getNumber());
        usernameLabel.setText(user.getUsername());

        userModel.requestTable(user.getId(),requestTable,customerColumn, estateColumn, addressColumn, numberColumn);
        userModel.reportTable(user.getId(),reportTable,estateNameColumn,customerColumn1, priceColumn, dateColumn1);
        userModel.estateTable(user.getId(),estatesTable,myestateNameColumn, myestateAddressColumn);
        userModel.boughtEstateTable(user.getId(),estatesTable1,boughtestateNameColumn, boughtestateAddressColumn);
    }

    @FXML
    public void selectEstate(MouseEvent event) throws IOException {
        Estate estate = userModel.pickEstate( estatesTable);
        setEstateID(event, estate, "edit-estate.fxml");
    }

    @FXML
    public void selectRequest(MouseEvent event) throws IOException {
        request = userModel.pickRequest( requestTable);
        estateLabel.setText(request.getEstate());
        priceLabel.setText(request.getPrice()+"");
        customerLabel.setText(request.getCustomer());
    }
    @FXML
    void acceptButton(ActionEvent event) throws IOException, SQLException {
        Calendar c = Calendar.getInstance();
        dataBase.query(dataBase, 
            "UPDATE db_estate.request \nSET "+
            " status = 'accepted', date = '"+new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(c.getTime())+"' \nWHERE idrequest = '"+request.getId()+"';"
        );
        dataBase.query(dataBase, 
            "UPDATE db_estate.estate \nSET "+
            " estateStatus = 'sold', estateNewOwner = '"+request.getCustomerID()+"' \nWHERE idestate = '"+request.getEstateID()+"';"
        );
        dataBase.query(dataBase, 
            "DELETE FROM db_estate.request \nWHERE estateID='"+request.getEstateID()+"';"
        );
        dataBase.query(dataBase,
            "INSERT INTO db_estate.report (estate, customer, owner, price, date)"+
            " VALUES ('"+estate.getName()+"', '"+request.getCustomerID()+"', '"+user.getId()+"', '"+estate.getPrice()+"', '"+new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(c.getTime())+"'); ");
        userModel.requestTable(user.getId(),requestTable,customerColumn, estateColumn, addressColumn, numberColumn);
        userModel.reportTable(user.getId(),reportTable,estateNameColumn,customerColumn1, priceColumn, dateColumn1);
        userModel.estateTable(user.getId(),estatesTable,myestateNameColumn, myestateAddressColumn);
        userModel.boughtEstateTable(user.getId(),estatesTable1,myestateNameColumn, myestateAddressColumn);
    }

    @FXML
    void switchToUser(ActionEvent event) throws IOException {
        switchScene(event, "user.fxml", "");
    }

    @FXML
    private Button backButton;

    @FXML
    private TableColumn<Request, String> customerColumn;

    @FXML
    private TableColumn<Report, String> customerColumn1;

    @FXML
    private TableColumn<Request, String> numberColumn;

    @FXML
    private Label customerLabel;

    @FXML
    private Label emailLabel;

    @FXML
    private TableColumn<Request, String> estateColumn;
    @FXML
    private TableColumn<Report, String> estateNameColumn;
    @FXML
    private TableColumn<Estate, String> boughtestateNameColumn;
    @FXML
    private TableColumn<Report, String> dateColumn1;

    @FXML
    private Label estateLabel;

    @FXML
    private TableView<Estate> estatesTable;

    @FXML
    private TableView<Estate> estatesTable1;

    @FXML
    private Label fullNameLabel;
    @FXML
    private TableColumn<Request, String> addressColumn;
    @FXML
    private TableColumn<Estate, String> boughtestateAddressColumn;
    

    @FXML
    private TableColumn<Report, String> priceColumn;

    @FXML
    private AnchorPane loginAnchorPane;

    @FXML
    private TableColumn<Estate, String> myestateAddressColumn;

    @FXML
    private TableColumn<Estate, String> myestateNameColumn;

    @FXML
    private TableColumn<Estate, String> myestateNameColumn1;

    @FXML
    private Label numberLabel;

    @FXML
    private Label priceLabel;

    @FXML
    private TableView<Request> requestTable;

    @FXML
    private ScrollPane scrollPane;

    @FXML
    private TableView<Report> reportTable;

    @FXML
    private Label usernameLabel;

    

}
