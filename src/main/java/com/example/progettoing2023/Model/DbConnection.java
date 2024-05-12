package com.example.progettoing2023.Model;

import java.sql.*;

public class DbConnection {
    public Connection connection = null;
    public Statement statement = null;
    public ResultSet rs = null;

    public void openConnection() {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection("jdbc:sqlite:src/main/java/com/example/progettoing2023/DB/database.db");
        } catch (SQLException | ClassNotFoundException sqle) {
            System.out.println("Error: " + sqle.getMessage());
        }
    }

    public void closeConnection() {
        try {
            connection.close();
        } catch(SQLException sqle) {
            System.out.println("Error: " + sqle.getMessage());
        }
    }
}
