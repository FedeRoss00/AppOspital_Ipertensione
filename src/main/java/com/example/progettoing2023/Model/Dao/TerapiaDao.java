package com.example.progettoing2023.Model.Dao;

import com.example.progettoing2023.Model.Terapia;

import java.sql.SQLException;
import java.util.List;

public interface TerapiaDao {

    void createTerapia(String idPaziente, String idTerapia, String nomeFarmaco, String dataInizio, String dataFine, String quantita, String indicazioni, boolean type);
    void createTerapiaSupp(String idPaziente, String idTerapia, String nomeFarmaco, String dataInizio, String dataFine, String quantita, String indicazioni, boolean type);
    void deleteTerapia(String dataInizio) throws SQLException;
    void modificaTerapia(Terapia terapia) throws SQLException;
    List<Terapia> getAllTerapie(String idPaziente) throws SQLException;
    List<Terapia> getAllTerapieSupp(String idPaziente) throws SQLException;
}
