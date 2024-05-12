package com.example.progettoing2023.Model.Dao;

import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Paziente;

import java.sql.SQLException;
import java.util.List;

public interface PazienteDao {
    Paziente getPazienteFromUsername(String username) throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException;
    Paziente getPazienteFromId(String idPaziente) throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException;
    List<String> getAllPazientiId() throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException;
    void inserisciDatiPaziente(String idPaziente, String idMedico, String fattoriDiRischio, String patologiePregresse, String ulterioriPatologie) throws SQLException;
    String getDatiPaziente(String idPaziente) throws SQLException;
    List<Paziente> getAllPazienti() throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException;
}
