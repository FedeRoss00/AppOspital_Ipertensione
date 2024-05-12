package com.example.progettoing2023.Model.Dao;

import com.example.progettoing2023.Model.User;
import java.sql.SQLException;

public interface UserDao {
    User getUser(String name) throws SQLException;
}
