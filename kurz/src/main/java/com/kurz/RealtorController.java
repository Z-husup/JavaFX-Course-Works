package com.kurz;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import com.kurz.model.RealtorModel;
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

public class RealtorController extends SceneController{
    public TableColumn<Estate,String> allestateNameColumn;
    public TableColumn<Estate,String> alltypeColumn;
    public TableColumn<Estate,Integer> allsizeColumn;
    public TableColumn<Estate,Integer> allroomsColumn;
    public TableColumn<Estate,Integer> allpriceColumn;
    public TableColumn<Estate,String> alladdressColumn;
    public TableColumn<Estate,String> allcityColumn;
    RealtorModel realtorModel = new RealtorModel();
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

        realtorModel.requestTable(user.getId(),requestTable,customerColumn, estateColumn, addressColumn, numberColumn);
        realtorModel.reportTable(user.getId(),reportTable,estateNameColumn,customerColumn1, priceColumn, dateColumn1);
        realtorModel.estateTable(
            user.getId(), 
            estatesTable, 
            allestateNameColumn, 
            allcityColumn, 
            allpriceColumn, 
            allroomsColumn, 
            allsizeColumn, 
            alladdressColumn, 
            alltypeColumn);
        }

    @FXML
    public void selectRequest(MouseEvent event) throws IOException {
        request = realtorModel.pickRequest( requestTable);
        estateLabel.setText(request.getEstate());
        priceLabel.setText(request.getPrice()+"");
        customerLabel.setText(request.getCustomer());
        addressLabel.setText(request.getEstateAddress());
        numberLabel.setText(owner.getNumber());
    }
    @FXML
    void acceptButton(ActionEvent event) throws IOException, SQLException {
        Calendar c = Calendar.getInstance();
        dataBase.query(dataBase, 
            "UPDATE db_estate.realtor_request \nSET "+
            " status = 'accepted', date = '"+new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(c.getTime())+"' \nWHERE idrequest = '"+request.getId()+"';"
        );
        dataBase.query(dataBase, 
            "DELETE FROM db_estate.realtor_request \nWHERE estateID='"+request.getEstateID()+"';"
        );
        dataBase.query(dataBase,
            "INSERT INTO db_estate.report (estate, customer, owner, price, date)"+
            " VALUES ('"+estate.getName()+"', '"+request.getCustomerID()+"', '"+user.getId()+"', '"+estate.getPrice()+"', '"+new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(c.getTime())+"'); ");
            realtorModel.requestTable(user.getId(),requestTable,customerColumn, estateColumn, addressColumn, numberColumn);
            userModel.reportTable(user.getId(),reportTable,estateNameColumn,customerColumn1, priceColumn, dateColumn1);
    }

    @FXML
    private void switchToLogIn(ActionEvent event) throws IOException {
        switchScene(event,  "login.fxml", "LOG-IN");
    }

    @FXML
    private Button backButton;

    @FXML
    private TableColumn<Request, String> customerColumn;


    @FXML
    private TableColumn<Request, String> numberColumn;

    @FXML
    private Label customerLabel;

    @FXML
    private Label emailLabel;

    @FXML
    private TableColumn<Request, String> estateColumn;
    @FXML
    private TableColumn<Request, String> dateColumn;

    @FXML
    private Label estateLabel;

    @FXML
    private TableView<Estate> estatesTable;

    @FXML
    private Label fullNameLabel;
    @FXML
    private TableColumn<Request, String> addressColumn;
    @FXML
    private TableColumn<Request, String> addressColumn1;

    @FXML
    private TableColumn<Request, String> incomeColumn;

    @FXML
    private AnchorPane loginAnchorPane;

    @FXML
    private TableColumn<Report, String> customerColumn1;
    @FXML
    private TableColumn<Report, String> estateNameColumn;
    @FXML
    private TableColumn<Report, String> dateColumn1;
    @FXML
    private TableColumn<Report, String> priceColumn;
    @FXML
    private TableView<Report> reportTable;
    @FXML
    private Label numberLabel;

    @FXML
    private Label priceLabel;

    @FXML
    private TableView<Request> requestTable;

    @FXML
    private ScrollPane scrollPane;

    @FXML
    private TableView<Request> transactionsTable;

    @FXML
    private Label usernameLabel;

    @FXML
    private Label addressLabel;


}
