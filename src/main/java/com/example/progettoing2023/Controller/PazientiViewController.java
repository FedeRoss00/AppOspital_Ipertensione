package com.example.progettoing2023.Controller;

import com.example.progettoing2023.Model.Dao.PazienteDao;
import com.example.progettoing2023.Model.Dao.RilevazioneDao;
import com.example.progettoing2023.Model.DaoImpl.PazienteDaoImpl;
import com.example.progettoing2023.Model.DaoImpl.RilevazioneDaoImpl;
import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Rilevazione;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.Collections;
import java.util.ResourceBundle;

public class PazientiViewController implements Initializable{
    public TableView<Rilevazione> tableRilevazioni;
    public TableColumn<Rilevazione, String> farmaci;
    public TableColumn<Rilevazione, String> date;
    public TableColumn<Rilevazione, Integer> PressioniD;
    public TableColumn<Rilevazione, Integer> PressioniS;
    public ObservableList<Rilevazione> listRilevazioni;


    public AnchorPane layerPane, leftPane;
    public ImageView menu, buttonAddRilevazioni;
    public Label emailLabel;
    public Button LogOutButton, buttonTerapia, buttonRilevazioni;
    public PazienteDao pazienteDao;
    public RilevazioneDao rilevazioneDao;
    public static PazientiViewController instance;
    public String username = LoginController.getInstance().username();
    public String data, listfarmaci, listquantita, diastolaPrima, sistolaPrima, sintomiPrima, indicazioniPrima;

    public PazientiViewController(){
        instance = this;
    }
    public static PazientiViewController getInstance(){
        return instance;
    }
    public String getDataSelect(){return data;}
    public String getListfarmaci(){return listfarmaci;}
    public String getListquantita(){return listquantita;}
    public String getDiastolaPrima(){return diastolaPrima;}
    public String getSistolaPrima(){return sistolaPrima;}
    public String getSintomiPrima(){return sintomiPrima;}
    public String getIndicazioniPrima(){return indicazioniPrima;}

    public void initialize(URL location, ResourceBundle resources) {
        pazienteDao = new PazienteDaoImpl();
        rilevazioneDao = new RilevazioneDaoImpl();
        setUsername(username);

        farmaci.setCellValueFactory(cellData -> cellData.getValue().getFarmaci());
        date.setCellValueFactory(cellData -> cellData.getValue().getGiorno());
        PressioniD.setCellValueFactory(cellData -> cellData.getValue().getDiast().asObject());
        PressioniS.setCellValueFactory(cellData -> cellData.getValue().getSist().asObject());

        //inizializzazione tabella
        try {
            listRilevazioni = FXCollections.observableArrayList(rilevazioneDao.getAllRilevazioni(pazienteDao.getPazienteFromUsername(username).getId()));
        } catch (SQLException | NullDoseException | NullStringException | NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }

        Collections.reverse(listRilevazioni);
        tableRilevazioni.setItems(listRilevazioni);

        tableRilevazioni.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2 && !tableRilevazioni.getSelectionModel().isEmpty()) {
                // La riga è stata cliccata una volta e non è vuota
                Rilevazione selectedItem = tableRilevazioni.getSelectionModel().getSelectedItem();

                data = String.valueOf(selectedItem.getGiorno().getValue());
                listfarmaci = String.valueOf(selectedItem.getFarmaci().getValue());
                listquantita = selectedItem.getQuantita();
                diastolaPrima = String.valueOf(selectedItem.getDiast().getValue());
                sistolaPrima = String.valueOf(selectedItem.getSist().getValue());
                sintomiPrima = String.valueOf(selectedItem.getSintomi());
                indicazioniPrima = String.valueOf(selectedItem.getIndicazioni());

                try {
                    //cambiare pagina a modifica terapie
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/ModificaRilevazione.fxml"));
                    Parent root = loader.load();

                    Stage stage = new Stage();
                    stage.setScene(new Scene(root));
                    stage.setResizable(false);
                    stage.show();

                    Stage currentStage = (Stage) tableRilevazioni.getScene().getWindow();
                    currentStage.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

        layerPane.setVisible(false);

        FadeTransition fadeTransition = new FadeTransition(Duration.seconds(0.15), layerPane);
        fadeTransition.setFromValue(1);
        fadeTransition.setToValue(0);
        fadeTransition.play();

        TranslateTransition translateTransition = new TranslateTransition(Duration.seconds(0.15), leftPane);
        translateTransition.setByX(-600);
        translateTransition.play();

        menu.setOnMouseClicked(event -> {
            layerPane.setVisible(true);

            FadeTransition fadeTransition1 = new FadeTransition(Duration.seconds(0.15), layerPane);
            fadeTransition1.setToValue(0);
            fadeTransition1.setToValue(0.15);
            fadeTransition1.play();

            TranslateTransition translateTransition1 = new TranslateTransition(Duration.seconds(0.15), leftPane);
            translateTransition1.setByX(+600);
            translateTransition1.play();
        });

        layerPane.setOnMouseClicked(event -> {
            FadeTransition fadeTransition1 = new FadeTransition(Duration.seconds(0.15), layerPane);
            fadeTransition1.setToValue(0.15);
            fadeTransition1.setToValue(0);
            fadeTransition1.play();

            fadeTransition1.setOnFinished(event1 -> {
                layerPane.setVisible(false);
            });

            TranslateTransition translateTransition1 = new TranslateTransition(Duration.seconds(0.15), leftPane);
            translateTransition1.setByX(-600);
            translateTransition1.play();
        });

        buttonAddRilevazioni.setOnMouseClicked((event -> {
            try {
                FXMLLoader Rilevazione = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/NuovaRilevazione.fxml"));
                Parent root = Rilevazione.load();

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setResizable(false);
                stage.show();

                Stage currentStage = (Stage) buttonAddRilevazioni.getScene().getWindow();
                currentStage.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }));
    }

    public void openTerapia() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {
        if(pazienteDao.getPazienteFromUsername(username).getTerapia() != null) {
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
        }else{
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Attenzione");
            alert.setHeaderText(null);
            alert.setContentText("Terapia non ancora specificata!");

            alert.showAndWait();
        }
    }

    public void setUsername(String username){this.emailLabel.setText("Welcome, "+ username);}
    public void backToLogin(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Login/login.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.show();

            // Chiudi la finestra corrente
            Stage currentStage = (Stage) LogOutButton.getScene().getWindow();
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

}
