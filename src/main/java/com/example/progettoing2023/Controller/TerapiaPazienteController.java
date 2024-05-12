package com.example.progettoing2023.Controller;

import com.example.progettoing2023.Model.Dao.PazienteDao;
import com.example.progettoing2023.Model.DaoImpl.PazienteDaoImpl;
import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Paziente;
import com.example.progettoing2023.Model.Terapia;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;


public class TerapiaPazienteController implements Initializable {

    public AnchorPane layerPane, leftPane;
    public ImageView menu;
    public Button logOutButton;
    public Button buttonRilevazioni;
    public Button buttonTerapia;
    public Button NewTerapia;
    public Label emailLabel;
    public Label dataInizioLabel, dataFineLabel, descrizioneLabel, nomeMedicoLabel;

    public String username = LoginController.getInstance().username();
    PazienteDao pazienteDao;

    public void initialize(URL location, ResourceBundle resources) {
        setUserName(username);

        layerPane.setVisible(false);

        FadeTransition fadeTransition= new FadeTransition(Duration.seconds(0.15), layerPane);
        fadeTransition.setFromValue(1);
        fadeTransition.setToValue(0);
        fadeTransition.play();

        TranslateTransition translateTransition= new TranslateTransition(Duration.seconds(0.15), leftPane);
        translateTransition.setByX(-600);
        translateTransition.play();

        menu.setOnMouseClicked(event -> {
            layerPane.setVisible(true);

            FadeTransition fadeTransition1= new FadeTransition(Duration.seconds(0.15), layerPane);
            fadeTransition1.setToValue(0);
            fadeTransition1.setToValue(0.15);
            fadeTransition1.play();

            TranslateTransition translateTransition1= new TranslateTransition(Duration.seconds(0.15), leftPane);
            translateTransition1.setByX(+600);
            translateTransition1.play();
        });

        layerPane.setOnMouseClicked(event -> {
            FadeTransition fadeTransition1= new FadeTransition(Duration.seconds(0.15), layerPane);
            fadeTransition1.setToValue(0.15);
            fadeTransition1.setToValue(0);
            fadeTransition1.play();

            fadeTransition1.setOnFinished(event1 -> {
                layerPane.setVisible(false);
            });

            TranslateTransition translateTransition1= new TranslateTransition(Duration.seconds(0.15), leftPane);
            translateTransition1.setByX(-600);
            translateTransition1.play();
        });

        try {
            initializeTerapia();
        } catch (NullDoseException e) {
            throw new RuntimeException(e);
        } catch (NullStringException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }
    }

    public void setUserName(String user){
        this.emailLabel.setText("Welcome, " + user);
    }
    public void logOut(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Login/login.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.show();

            // Chiudi la finestra corrente
            Stage currentStage = (Stage) logOutButton.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void openRilevazioni(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/PazientiView.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.show();

            // Chiudi la finestra corrente
            Stage currentStage = (Stage) buttonRilevazioni.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void openTerapia(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/TerapiaPaziente.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.show();

            Stage currentStage = (Stage) emailLabel.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void segnalaTerapia(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/NuovaTerapiaSupp.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.show();

            // Chiudi la finestra corrente
            Stage currentStage = (Stage) buttonRilevazioni.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    public void initializeTerapia() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {
        pazienteDao = new PazienteDaoImpl();
        Paziente paziente = null ;

        try {
            paziente = pazienteDao.getPazienteFromUsername(username);
        } catch (SQLException | NullDoseException | NullStringException | NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }

        if(paziente.getTerapia() != null){
            dataInizioLabel.setText(paziente.getTerapia().getDataInizio());
            dataFineLabel.setText(paziente.getTerapia().getDataFine());

            String res = "";
            String[] farmaci = paziente.getTerapia().getNomeFarmaci().split(", ");
            String[] quantita = paziente.getTerapia().getQuantita().split(", ");
            String[] indicazioni = paziente.getTerapia().getIndicazioni().split(", ");

            for (int i = 0; i < farmaci.length; i++) {
                res += i + 1 + ". " + farmaci[i] + ", quantità: " + quantita[i] + ", indicazioni: " + indicazioni[i] + "\n";
            }

            descrizioneLabel.setText(res);
            nomeMedicoLabel.setText("Medico di riferimento: " + paziente.getMedicoRif());
        }
    }
}
