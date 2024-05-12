package com.example.progettoing2023.Controller;

import com.example.progettoing2023.Model.Dao.PazienteDao;
import com.example.progettoing2023.Model.Dao.RilevazioneDao;
import com.example.progettoing2023.Model.DaoImpl.PazienteDaoImpl;
import com.example.progettoing2023.Model.DaoImpl.RilevazioneDaoImpl;
import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Paziente;
import com.example.progettoing2023.Model.Rilevazione;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class MediciViewController implements Initializable{
    //elementi javafx
    public AnchorPane layerPane, leftPane;
    public Button logOutButton, HP;
    public ComboBox choicePazienti;
    public Label emailLabel;
    public ImageView menu;
    public TextFlow pazientiDaControllareFlow;

    //variabili globali
    public PazienteDao pazienteDao;
    private static MediciViewController instance;
    public String idPazienteSelezionato = "";

    public void initialize(URL location, ResourceBundle resources) {
        setUserName(LoginController.getInstance().username());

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

        pazienteDao = new PazienteDaoImpl();
        ObservableList<String> pazienti = FXCollections.observableArrayList();

        //inizializzazione lista dei pazienti
        try {
            List<Paziente> pazientiList = pazienteDao.getAllPazienti();
            for(Paziente p: pazientiList)
                pazienti.add(p + " | " + p.getCognome() + " " + p.getNome());

        } catch (SQLException | NullDoseException | NullStringException | NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }

        choicePazienti.setItems(pazienti);

        try {
            checkAndamentoTerapie();
        } catch (NullDoseException | NullStringException | SQLException | NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }

        try {
            checkAndamentoPressioni();
        } catch (NullDoseException | NullStringException | SQLException | NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }

    }

    public MediciViewController(){
        instance = this;
    }
    public static MediciViewController getInstance(){
        return instance;
    }
    public String PazienteSele(){
        return idPazienteSelezionato;
    }
    private void setUserName(String user){
            this.emailLabel.setText("Welcome, " + user);
    }
    public void getHomePage(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Medici/MediciView.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.show();

            // Chiudi la finestra corrente
            Stage currentStage = (Stage) HP.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void selectPaziente(){
       idPazienteSelezionato = choicePazienti.getSelectionModel().getSelectedItem().toString().split(" | ")[0];

       try {
           FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Medici/RevisionePaziente.fxml"));
           Parent root = loader.load();

           Stage stage = new Stage();
           stage.setScene(new Scene(root));
           stage.setResizable(false);
           stage.show();

           Stage currentStage = (Stage) choicePazienti.getScene().getWindow();
           currentStage.close();
       } catch (IOException e) { e.printStackTrace();}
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
    private void checkAndamentoTerapie() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {
        pazienteDao = new PazienteDaoImpl();

        List<String> listaPazienti = pazienteDao.getAllPazientiId();
        List<String> pazientiToCheck = new ArrayList<>();

        for(String paziente: listaPazienti){
            if(!check3day(paziente)){
                pazientiToCheck.add(paziente);
            }
        }

        if(pazientiToCheck.toArray().length > 0){
            Text text= new Text("\nPazienti da controllare (andamento terapia): ");
            text.setFont(Font.font("Calibri", FontWeight.BOLD, 13));
            text.setFill(Color.RED);

            pazientiDaControllareFlow.getChildren().add(text);

            for(String idPaziente: pazientiToCheck){
                Paziente p = pazienteDao.getPazienteFromId(idPaziente);
                pazientiDaControllareFlow.getChildren().add(new Text("\n- " + p.getId() + " | " + p.getNome() + " " + p.getCognome()));
            }
        }
    }
    private boolean check3day(String idPaziente) throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException {
        RilevazioneDao rilevazioneDao = new RilevazioneDaoImpl();

        pazienteDao = new PazienteDaoImpl();
        Paziente paziente = pazienteDao.getPazienteFromId(idPaziente);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate today = LocalDate.now();

        if(paziente.getTerapia() == null)
            return true;
        if((today.getYear() < Integer.parseInt(paziente.getTerapia().getDataInizio().substring(0,4))) || (today.getMonthValue() < Integer.parseInt(paziente.getTerapia().getDataInizio().substring(5,7))) ||
                (today.getDayOfMonth() - Integer.parseInt(paziente.getTerapia().getDataInizio().substring(8, 10)) < 3))
            return true;

        List<Rilevazione> rilevazioniPaziente = rilevazioneDao.getAllRilevazioni(idPaziente);
        List<Rilevazione> ril3check = new ArrayList<>();

        //cerco le rilevazioni dei 3 giorni precedenti
        rilevazioniPaziente.forEach(rilevazione -> {
            if(LocalDate.parse(rilevazione.getGiorno().get(), formatter).isEqual(today.minusDays(1)) ||
                    LocalDate.parse(rilevazione.getGiorno().get(), formatter).isEqual(today.minusDays(2)) ||
                    LocalDate.parse(rilevazione.getGiorno().get(), formatter).isEqual(today.minusDays(3)) ){
                ril3check.add(rilevazione);
            }
        });

        ril3check.stream().sorted();

        //verifico che le rilevazioni nei 3 giorni precedenti siano sbagliate
        int rilCount =  3 - ril3check.toArray().length;
        for(Rilevazione rilevazione: ril3check){
            if (!rilevazione.getFarmaci().equals(paziente.getTerapia().getNomeFarmaci()) ||
                    !rilevazione.getQuantita().equals(paziente.getTerapia().getQuantita())) {
                rilCount++;
            }
        }
        if(rilCount >= 3){
            return false;
        }
        return true;
    }
    private void checkAndamentoPressioni() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {

        pazienteDao = new PazienteDaoImpl();

        List<String> listaPazienti = pazienteDao.getAllPazientiId();

        List<String> pazientiToCheck = new ArrayList<>();

        for(String paziente: listaPazienti){
            if(check3press(paziente) == 1){
                pazientiToCheck.add(paziente);
            }else if(check3press(paziente)== 2){
            }
        }

        if(pazientiToCheck.toArray().length > 0){
            Text text= new Text("\nPazienti da controllare (andamento pressioni): ");
            text.setFont(Font.font("Calibri", FontWeight.BOLD, 13));
            text.setFill(Color.RED);

            pazientiDaControllareFlow.getChildren().add(text);

            for(String paziente: pazientiToCheck){
                pazientiDaControllareFlow.getChildren().add(new Text("\n- " + paziente));
            }
        }

    }
    private int check3press(String id) throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException{
        RilevazioneDao rilevazioneDao = new RilevazioneDaoImpl();

        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        List<Rilevazione> rilevazioniPaziente = rilevazioneDao.getAllRilevazioni(id);

        List<Rilevazione> ril3check = new ArrayList<>();

        //cerco le rilevazioni dei 3 giorni precedenti
        rilevazioniPaziente.forEach(rilevazione -> {
            if(LocalDate.parse(rilevazione.getGiorno().get(), formatter).isEqual(today.minusDays(1)) ||
                    LocalDate.parse(rilevazione.getGiorno().get(), formatter).isEqual(today.minusDays(2)) ||
                    LocalDate.parse(rilevazione.getGiorno().get(), formatter).isEqual(today.minusDays(3)) ){
                ril3check.add(rilevazione);
            }
        });


        for(Rilevazione rilevazione: ril3check){
            if((rilevazione.getSist().getValue() >= 160 && rilevazione.getSist().getValue() <= 179 && rilevazione.getDiast().getValue() >= 100 && rilevazione.getDiast().getValue() <= 109) ||
                   (rilevazione.getSist().getValue() >= 140 && rilevazione.getSist().getValue() <= 149 && rilevazione.getDiast().getValue() <= 90) ||
                    (rilevazione.getSist().getValue() >= 150 && rilevazione.getDiast().getValue() <= 90)){
                return 1;
            }if( (rilevazione.getSist().getValue() >= 180 && rilevazione.getDiast().getValue() >= 110)){
                return 2;
            }
        }

        return 0;

    }
}



