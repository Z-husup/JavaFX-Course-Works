package com.kurz;

import java.io.IOException;
import java.sql.SQLException;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import com.kurz.database.DataBase;
import com.kurz.objects.Estate;
import com.kurz.objects.Token;
import com.kurz.objects.User;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class SceneController {
    
    User user;
    User owner;
    Estate estate;
    static DataBase dataBase = new DataBase();
    static String token;
    static Parent root;
    private static ScrollPane mainLayout;


    static boolean checkToken(String token) throws SQLException{
        Token Token = new Token();
        String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Calendar.getInstance().getTime());
        ResultSet tokens = dataBase.resultSetQuery(dataBase, 
            "SELECT userID FROM db_estate.token WHERE token = '"+token+"' AND tokenExpirationTime > '"+currentTime+"';"
            );
        boolean check = false;
        while(tokens.next()){
            check = true;
            Token.setUserID(tokens.getInt("userID"));
        }
        return check;
    }

    static User getUser(String token) throws SQLException{
        User user = new User();
        ResultSet userSet = dataBase.resultSetQuery(dataBase, 
            "SELECT * FROM db_estate.user WHERE iduser = (SELECT userID FROM db_estate.token WHERE token = '"+token+"');"
            );
        while(userSet.next()){
            user.setUsername(userSet.getString("userName"));
            user.setEmail(userSet.getString("userEmail"));
            user.setFullname(userSet.getString("userFullName"));
            user.setNumber(userSet.getString("userNumber"));
            user.setId(userSet.getInt("iduser"));
            user.setType(userSet.getString("userType"));
        }
        return user;
    }

    static Estate getEstate() throws SQLException{
        Estate estate = new Estate();
        ResultSet estateSet = dataBase.resultSetQuery(dataBase, 
            "SELECT * FROM db_estate.estate WHERE idestate = '"+getEstateID()+"';"
            );
        while(estateSet.next()){
            estate.setId(estateSet.getInt("idestate"));
            estate.setName(estateSet.getString("estateName"));
            estate.setAddress(estateSet.getString("estateAddress"));
            estate.setCity(estateSet.getString("estateCity"));
            estate.setDate(estateSet.getDate("estatePostedDate"));
            estate.setOwnerID(estateSet.getInt("estateOwnerID"));
            estate.setPrice(estateSet.getInt("estatePrice"));
            estate.setImage1(estateSet.getString("estateImage1"));
        }
        return estate;
    }

    static User getOwner(String userID) throws SQLException{
        User user = new User();
        ResultSet userSet = dataBase.resultSetQuery(dataBase, 
            "SELECT * FROM db_estate.user WHERE iduser = '"+userID+"';"
            );
        while(userSet.next()){
            user.setNumber(userSet.getString("userNumber"));
        }
        return user;
    }

    static String getToken() {
        try {
            File file = new File("token.txt");
            BufferedReader br = new BufferedReader(new FileReader(file));
            return br.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return token;
    }

    public static void setEstateID(MouseEvent event, Estate estate, String fxml) throws IOException {
        if (estate != null){
            FileWriter writerObj = new FileWriter("estate.txt", false);
            writerObj.write(Integer.toString(estate.getId()));
            writerObj.close();
            switchScene( event, fxml, "Estate");
        }
    }

    static String getEstateID() {
        try {
            File file = new File("estate.txt");
            BufferedReader br = new BufferedReader(new FileReader(file));
            return br.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    

    void switchScene(ActionEvent event, String fxml, String title) throws IOException {
        FXMLLoader loader=new FXMLLoader();
        loader.setLocation(SceneController.class.getResource(fxml));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        mainLayout=loader.load();
        stage.getScene().setRoot(mainLayout);
    }
    static void switchScene(MouseEvent event, String fxml, String title) throws IOException {
        FXMLLoader loader=new FXMLLoader();
        loader.setLocation(SceneController.class.getResource(fxml));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        mainLayout=loader.load();
        stage.getScene().setRoot(mainLayout);
    }

    static Connection dbConnection() throws SQLException {
        return dataBase.dbConnection();
    }

    public static void uploadImage(Label image, ImageView imageView) throws IOException, SQLException {
        FileChooser fileChooser = new FileChooser();
        File file  = fileChooser.showOpenDialog(new Stage());
        String path;
        InputStream is = null;
        OutputStream os = null;
        try {
            is = new FileInputStream(new File(file.getPath()));
            path = "src\\main\\resources\\img\\"+file.getName();
            os = new FileOutputStream(new File(path));
            byte[] buffer = new byte[1024];
            int length;
            while ((length = is.read(buffer)) > 0) {
                os.write(buffer, 0, length);
            }
            image.setText("src/main/resources/img/"+file.getName());
        } finally {
            is.close();
            os.close();
        }
    }

    
}
