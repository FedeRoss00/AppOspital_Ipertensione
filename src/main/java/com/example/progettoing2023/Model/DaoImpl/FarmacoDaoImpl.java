package com.example.progettoing2023.Model.DaoImpl;

import com.example.progettoing2023.Model.Dao.FarmacoDao;
import com.example.progettoing2023.Model.DbConnection;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FarmacoDaoImpl implements FarmacoDao {
    DbConnection farmacoConnection;

    @Override
    public List<String> getFarmaci() throws SQLException {
        farmacoConnection = new DbConnection();
        farmacoConnection.openConnection();

        ArrayList<String> farmaci = new ArrayList<>();

        farmacoConnection.statement = farmacoConnection.connection.createStatement();
        farmacoConnection.rs = farmacoConnection.statement.executeQuery("SELECT nome_farmaco FROM farmaci");

        while(farmacoConnection.rs.next()){
            farmaci.add(farmacoConnection.rs.getString("nome_farmaco"));
        }

        farmacoConnection.closeConnection();

        return farmaci;
    }
}
