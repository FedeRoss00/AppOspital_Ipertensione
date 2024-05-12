package com.example.progettoing2023.Model.DaoImpl;

import com.example.progettoing2023.Model.Dao.PazienteDao;
import com.example.progettoing2023.Model.DbConnection;
import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Paziente;
import com.example.progettoing2023.Model.Terapia;

import java.sql.SQLException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class PazienteDaoImpl implements PazienteDao {

    DbConnection patientConnection;

    public List<Paziente> getAllPazienti() throws SQLException{
        patientConnection = new DbConnection();
        patientConnection.openConnection();

        List<Paziente> pazienti = new ArrayList<>();

        String query = "SELECT pazienti.id_paziente, nome, cognome, email, fattori_di_rischio, patologie_pregresse, ulteriori_patologie, email_medico, id_terapia\n" +
                "FROM pazienti;";

        patientConnection.statement = patientConnection.connection.createStatement();
        patientConnection.rs = patientConnection.statement.executeQuery(query);

        while(patientConnection.rs.next()){

            pazienti.add(new Paziente(
                    patientConnection.rs.getString("nome"),
                    patientConnection.rs.getString("cognome"),
                    patientConnection.rs.getString("email"),
                    patientConnection.rs.getString("email_medico"),
                    patientConnection.rs.getString("fattori_di_rischio"),
                    patientConnection.rs.getString("patologie_pregresse"),
                    patientConnection.rs.getString("ulteriori_patologie")
            ));
        }

        patientConnection.closeConnection();
        return pazienti;

    }
    @Override
    public Paziente getPazienteFromUsername(String username) throws SQLException, NullDoseException, NullStringException {
        patientConnection = new DbConnection();
        patientConnection.openConnection();

        patientConnection.statement = patientConnection.connection.createStatement();
        patientConnection.rs = patientConnection.statement.executeQuery(
                "SELECT pazienti.id_paziente, nome, cognome, email, fattori_di_rischio, patologie_pregresse, ulteriori_patologie, email_medico, id_terapia " +
                        "FROM pazienti WHERE pazienti.email = '" + username + "'"
        );

        Paziente patient = null;
        if(patientConnection.rs.getString("id_terapia") ==  null){
            patient = new Paziente(
                    patientConnection.rs.getString("nome"),
                    patientConnection.rs.getString("cognome"),
                    patientConnection.rs.getString("email"),
                    patientConnection.rs.getString("email_medico"),
                    patientConnection.rs.getString("fattori_di_rischio"),
                    patientConnection.rs.getString("patologie_pregresse"),
                    patientConnection.rs.getString("ulteriori_patologie")
            );
        }else{
            patientConnection.statement = patientConnection.connection.createStatement();
            patientConnection.rs = patientConnection.statement.executeQuery(
                    "SELECT pazienti.id_paziente, nome, cognome, email, terapie.id_terapia, terapie.nome_farmaco, data_inizio, data_fine, quantita, indicazioni, terapie.id_paziente, type, fattori_di_rischio, patologie_pregresse, ulteriori_patologie, email_medico " +
                    "FROM pazienti JOIN terapie on terapie.id_terapia = pazienti.id_terapia WHERE pazienti.email = '" + username + "'");

            patient = new Paziente(
                    patientConnection.rs.getString("nome"),
                    patientConnection.rs.getString("cognome"),
                    patientConnection.rs.getString("email"),
                    new Terapia(
                            patientConnection.rs.getString("nome_farmaco"),
                            patientConnection.rs.getString("data_inizio"),
                            patientConnection.rs.getString("data_fine"),
                            patientConnection.rs.getString("quantita"),
                            patientConnection.rs.getString("indicazioni"),
                            patientConnection.rs.getBoolean("type")
                    ),
                    patientConnection.rs.getString("email_medico"),
                    patientConnection.rs.getString("fattori_di_rischio"),
                    patientConnection.rs.getString("patologie_pregresse"),
                    patientConnection.rs.getString("ulteriori_patologie")
            );
        }
        patientConnection.closeConnection();
        return patient;
    }

    @Override
    public Paziente getPazienteFromId(String idPaziente) throws SQLException, NullDoseException, NullStringException {
        patientConnection = new DbConnection();
        patientConnection.openConnection();

        patientConnection.statement = patientConnection.connection.createStatement();
        patientConnection.rs = patientConnection.statement.executeQuery(
                "SELECT id_paziente, nome, cognome, email, fattori_di_rischio, patologie_pregresse, ulteriori_patologie, email_medico, id_terapia " +
                        "FROM pazienti WHERE pazienti.id_paziente = '" + idPaziente + "'"
        );

        Paziente patient = null;
        if(patientConnection.rs.getString("id_terapia") ==  null){
            patient = new Paziente(
                    patientConnection.rs.getString("nome"),
                    patientConnection.rs.getString("cognome"),
                    patientConnection.rs.getString("email"),
                    patientConnection.rs.getString("email_medico"),
                    patientConnection.rs.getString("fattori_di_rischio"),
                    patientConnection.rs.getString("patologie_pregresse"),
                    patientConnection.rs.getString("ulteriori_patologie")
            );
        }else{
            patientConnection.statement = patientConnection.connection.createStatement();
            patientConnection.rs = patientConnection.statement.executeQuery(
                    "SELECT pazienti.id_paziente, nome, cognome, email, terapie.id_terapia, terapie.nome_farmaco, data_inizio, data_fine, quantita, indicazioni, terapie.id_paziente, type, fattori_di_rischio, patologie_pregresse, ulteriori_patologie, email_medico " +
                            "FROM pazienti JOIN terapie on terapie.id_terapia = pazienti.id_terapia WHERE pazienti.id_paziente = '" + idPaziente + "'");

            patient = new Paziente(
                    patientConnection.rs.getString("nome"),
                    patientConnection.rs.getString("cognome"),
                    patientConnection.rs.getString("email"),
                    new Terapia(
                            patientConnection.rs.getString("nome_farmaco"),
                            patientConnection.rs.getString("data_inizio"),
                            patientConnection.rs.getString("data_fine"),
                            patientConnection.rs.getString("quantita"),
                            patientConnection.rs.getString("indicazioni"),
                            patientConnection.rs.getBoolean("type")
                    ),
                    patientConnection.rs.getString("email_medico"),
                    patientConnection.rs.getString("fattori_di_rischio"),
                    patientConnection.rs.getString("patologie_pregresse"),
                    patientConnection.rs.getString("ulteriori_patologie")
            );
        }
        patientConnection.closeConnection();
        return patient;
    }

    public List<String> getAllPazientiId() throws SQLException {
        patientConnection = new DbConnection();
        patientConnection.openConnection();

        List<String> ids = new ArrayList<>();

        String query = "SELECT id_paziente FROM pazienti";

        patientConnection.statement = patientConnection.connection.createStatement();
        patientConnection.rs = patientConnection.statement.executeQuery(query);

        while(patientConnection.rs.next()){
            ids.add(patientConnection.rs.getString("id_paziente"));
        }

        patientConnection.closeConnection();
        return ids;

    }

    @Override
    public void inserisciDatiPaziente(String idPaziente, String idMedico, String fattoriDiRischio, String patologiePregresse, String ulterioriPatologie) throws SQLException {
        patientConnection = new DbConnection();
        patientConnection.openConnection();

        String query = "UPDATE pazienti SET fattori_di_rischio = '" + fattoriDiRischio + "', patologie_pregresse = '" + patologiePregresse + "', ulteriori_patologie = '" + ulterioriPatologie + "'" +
                "WHERE id_paziente = '" + idPaziente + "';" +

                "INSERT INTO log_modifica_dati_pazienti (id_medico, id_paziente, data) " +
                "VALUES ('" + idMedico + "', '" + idPaziente + "', '" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd, HH:mm:ss")) + "');";

        patientConnection.statement = patientConnection.connection.createStatement();
        patientConnection.statement.executeUpdate(query);

        patientConnection.closeConnection();
    }

    public String getDatiPaziente(String idPaziente) throws SQLException {
        patientConnection = new DbConnection();
        patientConnection.openConnection();

        String query = "SELECT * FROM pazienti WHERE id_paziente = '" + idPaziente + "';";

        patientConnection.statement = patientConnection.connection.createStatement();
        patientConnection.rs = patientConnection.statement.executeQuery(query);

        String datiPaziente = "";

        if (patientConnection.rs.next()) {
            String fattoriDiRischio = patientConnection.rs.getString("fattori_di_rischio");
            String patologiePregresse = patientConnection.rs.getString("patologie_pregresse");
            String ulterioriPatologie = patientConnection.rs.getString("ulteriori_patologie");

            datiPaziente = "Fattori di rischio: " + fattoriDiRischio + "\n" +
                    "Patologie pregresse: " + patologiePregresse + "\n" +
                    "Ulteriori patologie: " + ulterioriPatologie;
        }

        patientConnection.closeConnection();

        return datiPaziente;
    }


}