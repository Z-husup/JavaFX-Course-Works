package com.kurz.model;

import java.io.FileWriter;
import java.io.IOException;
import java.security.SecureRandom;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import com.kurz.database.DataBase;

public class Login{
    String token;
    static DataBase dataBase = new DataBase();

    private void createToken( int id) throws SQLException{
        Calendar c = Calendar.getInstance();    c.add(Calendar.DATE, 1);
        token = generateToken();
        dataBase.query(dataBase, 
            "INSERT INTO db_estate.token (token, tokenExpirationTime, userID) VALUES ('"+
            token+"', '"+
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
            .format(c.getTime())+"', '"+id+"'); "
            );
    }

    public String checkPassword(String username, String password) throws SQLException, IOException{
        ResultSet userSet = dataBase.resultSetQuery(dataBase, 
            "SELECT * FROM db_estate.user WHERE userName = '"+username+"' AND userPassword = '"+password+"' ;"
            );
            String b = "";
        while(userSet.next()){
            createToken(userSet.getInt("iduser"));
            if(userSet.getString("userType").equals("manager")){b = "manager";}
            if(userSet.getString("userType").equals("user")){b = "user";}
            if(userSet.getString("userType").equals("realtor")){b = "realtor";}
            FileWriter writerObj = new FileWriter("token.txt", false);
            writerObj.write(token);
            writerObj.close();
        }
        return b;
    }

    private String generateToken(){
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        final String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        for (int i = 0; i < 20; i++)
        {
            int randomIndex = random.nextInt(chars.length());
            sb.append(chars.charAt(randomIndex));
        }
        return sb.toString();
    }

    

}