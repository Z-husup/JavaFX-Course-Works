package com.kurz.model;

import java.io.File;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.kurz.database.DataBase;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class EstateModel {
    static DataBase dataBase = new DataBase();

    public void insertEstate(
            String    estateName, 
            String    estateAddress,
            String    estatePrice, 
            int       estateOwnerID, 
            String    estateSize, 
            String    estateType, 
            String    estateRooms, 
            String    estateCity, 
            String    estatePostedDate, 
            String    estateDescription, 
            String    estateStatus,
            String    image1,
            String    image2
            ){
        try {
        dataBase.query(dataBase,
            "INSERT INTO db_estate.estate (estateName,estateAddress,estatePrice,estateOwnerID,estateSize,estateType,estateRooms,estateCity,estatePostedDate,estateDescription,estateStatus,estateImage1,estateImage2) "+
            "VALUES ('"+estateName+ 
                "', '"+estateAddress+
                "', '"+estatePrice+
                "', '"+estateOwnerID+
                "', '"+estateSize+
                "', '"+estateType+
                "', '"+estateRooms+
                "', '"+estateCity+
                "', '"+estatePostedDate+
                "', '"+estateDescription+
                "', '"+estateStatus+
                "', '"+image1+
                "', '"+image2+"');");
        } catch (SQLException e) {
        e.printStackTrace();
        }
    }
    public void updateEstate(
            int estateID,
            String    estateName, 
            String    estateAddress,
            String    estatePrice, 
            String    estateSize, 
            String    estateType, 
            String    estateRooms, 
            String    estateCity, 
            String    estateDescription, 
            String    estateStatus,
            String    image1,
            String    image2
            ){
        try {
        dataBase.query(dataBase,
            "UPDATE db_estate.estate \nSET"+
                " estateName = '"+estateName+ 
                "', estateAddress = '"+estateAddress+
                "', estatePrice = '"+estatePrice+
                "', estateSize = '"+estateSize+
                "', estateType = '"+estateType+
                "', estateRooms = '"+estateRooms+
                "', estateCity =  '"+estateCity+
                "', estateDescription = '"+estateDescription+
                "', estateStatus =  '"+estateStatus+
                "', estateImage1 =  '"+image1+
                "', estateImage2 =  '"+image2+
                "' \nWHERE idestate = '"+estateID+"';"
                );
        } catch (SQLException e) {
        e.printStackTrace();
        }
    }

    public Image setImageView( ResultSet rs, String imageColumn) throws SQLException{
        File file1 = new File(rs.getString(imageColumn));
        Image image = new Image(file1.toURI().toString());
        return image;
    }

}
    

