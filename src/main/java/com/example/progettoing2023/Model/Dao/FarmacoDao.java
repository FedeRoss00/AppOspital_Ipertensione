package com.example.progettoing2023.Model.Dao;

import java.sql.SQLException;
import java.util.List;

public interface FarmacoDao {
    List<String> getFarmaci() throws SQLException;
}
