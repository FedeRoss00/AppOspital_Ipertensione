package com.example.progettoing2023.Model.DaoImpl;

import com.example.progettoing2023.Model.Dao.UserDao;
import com.example.progettoing2023.Model.DbConnection;
import com.example.progettoing2023.Model.User;

import java.sql.SQLException;

public class UserDaoImpl implements UserDao {
    DbConnection userConnection;

    @Override
    public User getUser(String email) throws SQLException {
        userConnection = new DbConnection();
        userConnection.openConnection();

        userConnection.statement = userConnection.connection.createStatement();
        userConnection.rs = userConnection.statement.executeQuery("SELECT email, password, type FROM users WHERE email = '" + email + "' ");
        userConnection.rs.next();

        User user = new User(
                userConnection.rs.getString("email"),
                userConnection.rs.getString("password"),
                userConnection.rs.getBoolean("type")
        );

        userConnection.closeConnection();

        return user;


    }
}
