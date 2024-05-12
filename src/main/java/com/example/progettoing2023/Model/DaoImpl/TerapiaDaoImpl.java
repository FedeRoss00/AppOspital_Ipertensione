package com.example.progettoing2023.Model.DaoImpl;

import com.example.progettoing2023.Model.Dao.TerapiaDao;
import com.example.progettoing2023.Model.DbConnection;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Terapia;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TerapiaDaoImpl implements TerapiaDao {
    DbConnection trConnection;

    @Override
    public void createTerapia(String idPaziente, String idTerapia, String nomeFarmaco, String dataInizio, String dataFine, String quantita, String indicazioni, boolean type){
        trConnection = new DbConnection();
        trConnection.openConnection();

        String query = "INSERT INTO terapie VALUES" +
                "('" + idTerapia  + "','" + nomeFarmaco + "','" + dataInizio + "','" + dataFine + "','" + quantita + "','" + indicazioni + "','" + idPaziente + "','" + type + "');" +
                "UPDATE pazienti SET id_terapia = '" + idTerapia + "' " +
                "WHERE id_paziente = '" + idPaziente + "';";

        try {
            trConnection.statement = trConnection.connection.createStatement();
            trConnection.statement.executeUpdate(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally{
            trConnection.closeConnection();
        }

    }

    public void createTerapiaSupp(String idPaziente, String idTerapia, String nomeFarmaco, String dataInizio, String dataFine, String quantita, String indicazioni, boolean type){
        trConnection = new DbConnection();
        trConnection.openConnection();

        String query = "INSERT INTO terapie VALUES" +
                "('" + idTerapia  + "','" + nomeFarmaco + "','" + dataInizio + "','" + dataFine + "','" + quantita + "','" + indicazioni + "','" + idPaziente + "','" + type + "');";

        try {
            trConnection.statement = trConnection.connection.createStatement();
            trConnection.statement.executeUpdate(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally{
            trConnection.closeConnection();
        }

    }


    @Override
    public void deleteTerapia(String dataInizio) throws SQLException {
        trConnection = new DbConnection();
        trConnection.openConnection();

        String query = "DELETE FROM terapie WHERE data_inizio = '" + dataInizio + "' AND type <> 1";

        trConnection.statement = trConnection.connection.createStatement();
        trConnection.statement.executeUpdate(query);
        trConnection.closeConnection();
    }

    @Override
    public void modificaTerapia(Terapia terapia) throws SQLException {
        trConnection = new DbConnection();
        trConnection.openConnection();

        String query = "UPDATE terapie SET nome_farmaco = '" + terapia.getNomeFarmaci() + "', data_fine = '" + terapia.getDataFine() + "', quantita = '" + terapia.getQuantita() + "', indicazioni = '" + terapia.getIndicazioni() + "' " +
                "WHERE data_inizio = '" + terapia.getDataInizio() + "' AND type <> 'true';" ;

        trConnection.statement = trConnection.connection.createStatement();
        trConnection.statement.executeUpdate(query);

        trConnection.closeConnection();
    }

    public List<Terapia> getAllTerapie(String idPaziente) throws SQLException {
        List<Terapia> terapie = new ArrayList<>();

        trConnection = new DbConnection();
        trConnection.openConnection();

        String query = "SELECT terapie.id_terapia, nome_farmaco, data_inizio, data_fine, quantita, indicazioni, id_paziente, type FROM terapie " +
                "WHERE terapie.id_paziente = '" + idPaziente + "' AND type <> 'true';";


        trConnection.statement = trConnection.connection.createStatement();
        trConnection.rs = trConnection.statement.executeQuery(query);

        while(trConnection.rs.next()){
            try {
                terapie.add(new Terapia(
                        trConnection.rs.getString("nome_farmaco"),
                        trConnection.rs.getString("data_inizio"),
                        trConnection.rs.getString("data_fine"),
                        trConnection.rs.getString("quantita"),
                        trConnection.rs.getString("indicazioni"),
                        trConnection.rs.getBoolean("type")
                        ));
            } catch (NullStringException | NullDoseException e) {
                throw new RuntimeException(e);
            }
        }

        trConnection.closeConnection();
        return terapie;
    }

    @Override
    public List<Terapia> getAllTerapieSupp(String idPaziente) throws SQLException {
        List<Terapia> terapieSupp = new ArrayList<>();

        trConnection = new DbConnection();
        trConnection.openConnection();

        String query = "SELECT terapie.id_terapia, nome_farmaco, data_inizio, data_fine, quantita, indicazioni, id_paziente, type FROM terapie " +
                "WHERE terapie.id_paziente = '" + idPaziente + "' AND type = 'true';";


        trConnection.statement = trConnection.connection.createStatement();
        trConnection.rs = trConnection.statement.executeQuery(query);

        while(trConnection.rs.next()){
            try {
                terapieSupp.add(new Terapia(
                        trConnection.rs.getString("nome_farmaco"),
                        trConnection.rs.getString("data_inizio"),
                        trConnection.rs.getString("data_fine"),
                        trConnection.rs.getString("quantita"),
                        trConnection.rs.getString("indicazioni"),
                        trConnection.rs.getBoolean("type")
                ));
            } catch (NullStringException | NullDoseException e) {
                throw new RuntimeException(e);
            }
        }

        return terapieSupp;
    }
}
