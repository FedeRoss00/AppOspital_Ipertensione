package com.example.progettoing2023.Controller;

import com.example.progettoing2023.Model.Dao.PazienteDao;
import com.example.progettoing2023.Model.Dao.TerapiaDao;

import com.example.progettoing2023.Model.DaoImpl.PazienteDaoImpl;
import com.example.progettoing2023.Model.DaoImpl.TerapiaDaoImpl;
import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ResourceBundle;

public class TerapiaSuppController implements Initializable {

    //elementi javafx
    public Label emailLabel;
    public Button buttonSalvaTerapia, annullaButton;
    public DatePicker dataInizio, dataFine;
    public TextArea sintomiArea, terapiaArea;

    //variabili globali
    public String username = LoginController.getInstance().username();

    public void initialize(URL url, ResourceBundle rb){emailLabel.setText("Welcome, "+ username);}

    public void addTerapiaSupp() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {

        PazienteDao pazienteDao = new PazienteDaoImpl();
        TerapiaDao terapiaDao = new TerapiaDaoImpl();
        String idPaziente = pazienteDao.getPazienteFromUsername(username).getId();
        String idTerapia = "";

        if(terapiaArea.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Attenzione");
            alert.setHeaderText(null);
            alert.setContentText("Controllare che la terapia/patologia sia stata inserita!");

            alert.showAndWait();
        }else{
            if (dataFine.getValue() == null) {
                idTerapia = dataInizio.getValue().toString().substring(0, 3) + username.substring(0, 3) + LocalDateTime.now();
                terapiaDao.createTerapiaSupp(idPaziente, idTerapia, terapiaArea.getText(), dataInizio.getValue().toString(), "--", "1", sintomiArea.getText(), true);
            }else if(dataInizio.getValue() == null) {
                idTerapia = dataFine.getValue().toString().substring(0, 3) + username.substring(0, 3) + LocalDateTime.now();
                terapiaDao.createTerapiaSupp(idPaziente, idTerapia, terapiaArea.getText(), "--", dataFine.getValue().toString(), "1", sintomiArea.getText(), true);
            }else if(dataFine.getValue() == null && dataInizio.getValue() == null){
                    idTerapia = username.substring(0, 3) + LocalDateTime.now();
                    terapiaDao.createTerapiaSupp(idPaziente, idTerapia, terapiaArea.getText(), "--", "--", "1", sintomiArea.getText(), true);
            }else{
                idTerapia = dataInizio.getValue().toString().substring(0, 3) + dataFine.getValue().toString().substring(0, 3) + username.substring(0, 3) + LocalDateTime.now();
                terapiaDao.createTerapiaSupp(idPaziente, idTerapia, terapiaArea.getText(), dataInizio.getValue().toString(), dataFine.getValue().toString(), "1", sintomiArea.getText(), true);
            }

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/TerapiaPaziente.fxml"));
                Parent root = loader.load();

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setResizable(false);
                stage.show();

                Stage currentStage = (Stage) buttonSalvaTerapia.getScene().getWindow();
                currentStage.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void returnWindow(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/TerapiaPaziente.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.show();

            Stage currentStage = (Stage) annullaButton.getScene().getWindow();
            currentStage.close();


        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

