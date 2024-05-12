package com.example.progettoing2023.Model.DaoImpl;


import com.example.progettoing2023.Model.Dao.RilevazioneDao;
import com.example.progettoing2023.Model.DbConnection;
import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Paziente;
import com.example.progettoing2023.Model.Rilevazione;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RilevazioneDaoImpl implements RilevazioneDao {
    private DbConnection rlConnection;


    public void deleteRilevazione(String data) {

        rlConnection = new DbConnection();
        rlConnection.openConnection();

        String update = "DELETE FROM rilevazioni WHERE giorno = '" + data + "'";

        try{
            rlConnection.statement = rlConnection.connection.createStatement();
            rlConnection.statement.executeUpdate(update);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            rlConnection.closeConnection();
        }
    }

    @Override
    public boolean checkRilevazioneFromData(String data) throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException {
        rlConnection = new DbConnection();
        rlConnection.openConnection();


        String query = "SELECT ( EXISTS(SELECT 1 FROM rilevazioni " +
                "JOIN pazienti ON pazienti.id_paziente = rilevazioni.id_paziente " +
                "WHERE rilevazioni.giorno = '" + data + "')) AS res;";
        try {
            rlConnection.statement = rlConnection.connection.createStatement();
            rlConnection.rs = rlConnection.statement.executeQuery(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        boolean res = rlConnection.rs.getBoolean("res");

        rlConnection.closeConnection();
        return res;
    }

    @Override
    public void createRilevazione(String idRilevazione, Integer pressioneDiastolica, Integer pressioneSistolica,
                                  String giorno, String sintomi, String idPaziente, String farmaciAssunti, String quantita, String indicazioni) {

        rlConnection = new DbConnection();
        rlConnection.openConnection();

        String update = "INSERT INTO rilevazioni VALUES" +
                "('" + idRilevazione  + "','"  + pressioneDiastolica + "','" + pressioneSistolica + "','" + giorno + "','" + sintomi + "','" + idPaziente + "','" + farmaciAssunti +  "','" + quantita + "','" + indicazioni + "');";

        try{
            rlConnection.statement = rlConnection.connection.createStatement();
            rlConnection.statement.executeUpdate(update);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            rlConnection.closeConnection();
        }
    }

    public List<Rilevazione> getAllRilevazioni(String idPaziente) throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException {
        rlConnection = new DbConnection();
        rlConnection.openConnection();

        List<Rilevazione> rilevazioni = new ArrayList<>();

        String query = "SELECT id_rilevazione, pressione_diastolica, pressione_sistolica, giorno, sintomi, rilevazioni.id_paziente, farmaci_assunti, nome, cognome, email, fattori_di_rischio, patologie_pregresse, ulteriori_patologie, email_medico, rilevazioni.quantita, rilevazioni.indicazioni FROM rilevazioni " +
                        "JOIN pazienti ON pazienti.id_paziente = rilevazioni.id_paziente " +
                        "WHERE rilevazioni.id_paziente = '" + idPaziente + "'";

        try {
            rlConnection.statement = rlConnection.connection.createStatement();
            rlConnection.rs = rlConnection.statement.executeQuery(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        while(rlConnection.rs.next()){
            rilevazioni.add(new Rilevazione(
                    rlConnection.rs.getInt("pressione_diastolica"),
                    rlConnection.rs.getInt("pressione_sistolica"),
                    rlConnection.rs.getString("giorno"),
                    rlConnection.rs.getString("sintomi"),
                    new Paziente(
                            rlConnection.rs.getString("nome"),
                            rlConnection.rs.getString("cognome"),
                            rlConnection.rs.getString("email"),
                            rlConnection.rs.getString("email_medico"),
                            rlConnection.rs.getString("fattori_di_rischio"),
                            rlConnection.rs.getString("patologie_pregresse"),
                            rlConnection.rs.getString("ulteriori_patologie")
                    ),
                    rlConnection.rs.getString("farmaci_assunti"),
                    rlConnection.rs.getString("quantita"),
                    rlConnection.rs.getString("indicazioni")
            ));
        }
        rlConnection.closeConnection();
        return rilevazioni;
    }

}
