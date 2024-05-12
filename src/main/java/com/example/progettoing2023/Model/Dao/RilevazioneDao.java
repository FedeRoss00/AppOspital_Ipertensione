package com.example.progettoing2023.Model.Dao;

import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Rilevazione;

import java.sql.SQLException;
import java.util.List;

public interface RilevazioneDao {
    void createRilevazione(String idRilevazione, Integer pressioneDiastolica, Integer pressioneSistolica,
                           String giorno, String sintomi, String idPaziente, String farmaciAssunti, String quantita, String indicazioni) throws SQLException;
    List<Rilevazione> getAllRilevazioni(String idPaziente) throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException;
    void deleteRilevazione(String data)throws SQLException;
    boolean checkRilevazioneFromData(String data) throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException;

}
