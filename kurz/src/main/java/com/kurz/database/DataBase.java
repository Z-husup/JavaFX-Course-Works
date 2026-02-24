package com.kurz.database;

import java.sql.*;

public class DataBase {

    public Connection dbConnection() throws SQLException {
        String url="jdbc:mysql://localhost:3306/db_estate";
        String password="root";
        String username="root";
        Connection connection = DriverManager.getConnection(url, username, password);
        return connection;
    }
    public ResultSet resultSetQuery(DataBase dataBase, String query) throws SQLException {
        Statement statement = dataBase.dbConnection().createStatement();
        ResultSet resultSet = statement.executeQuery(query);
        return resultSet;
    }
    public void query(DataBase dataBase, String query) throws SQLException {
        Statement statement = dataBase.dbConnection().createStatement();
        statement.executeUpdate(query);
    }

}
