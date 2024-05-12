package com.example.progettoing2023.Controller;
import com.example.progettoing2023.Model.Dao.FarmacoDao;
import com.example.progettoing2023.Model.Dao.PazienteDao;
import com.example.progettoing2023.Model.Dao.RilevazioneDao;
import com.example.progettoing2023.Model.DaoImpl.FarmacoDaoImpl;
import com.example.progettoing2023.Model.DaoImpl.PazienteDaoImpl;
import com.example.progettoing2023.Model.DaoImpl.RilevazioneDaoImpl;

import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Paziente;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class NuovaRilevazioneController implements Initializable {
    public TextField sistolaField, diastolaField;
    public TextArea sintomiArea;
    public DatePicker data;
    public TextField Qua1, Qua2, Qua3, Qua4, Qua5, Qua6;
    public ChoiceBox<String> hour1, hour2, hour3, hour4, hour5, hour6;
    public ComboBox choiceFarmaco1, choiceFarmaco2, choiceFarmaco3, choiceFarmaco4, choiceFarmaco5, choiceFarmaco6;
    public AnchorPane anchorFarmaco1, anchorFarmaco2, anchorFarmaco3, anchorFarmaco4, anchorFarmaco5, anchorFarmaco6;
    public Label emailLabel;
    public Button buttonSalvaRilevazione;
    public Button annullaButton;

    public final String[] hour = {"nessuna indicazione", "a digiuno", "prima di mangiare","dopo mangiato", "prima di colazione", "dopo colazione", "prima di pranzo", "dopo pranzo", "prima di cena", "dopo cena"};
    public String username = LoginController.getInstance().username();
    public void initialize(URL url, ResourceBundle rb){

        setUserName(username);

        //inizializzo datapicker con la data corrente
        data.setValue(LocalDate.now());

        //inizializzazione lista indicazione di assunzione
        hour1.getItems().addAll(hour);
        hour2.getItems().addAll(hour);
        hour3.getItems().addAll(hour);
        hour4.getItems().addAll(hour);
        hour5.getItems().addAll(hour);
        hour6.getItems().addAll(hour);

        //inizializzazione farmaci disponibili
        ObservableList<String> farmaci = null;
        try {
            FarmacoDao farmacoDao = new FarmacoDaoImpl();
            farmaci = FXCollections.observableArrayList(farmacoDao.getFarmaci());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        choiceFarmaco1.setItems(farmaci);
        choiceFarmaco2.setItems(farmaci);
        choiceFarmaco3.setItems(farmaci);
        choiceFarmaco4.setItems(farmaci);
        choiceFarmaco5.setItems(farmaci);
        choiceFarmaco6.setItems(farmaci);
    }

    public void setUserName(String user){
        this.emailLabel.setText("Welcome, "+ user);
    }

    public void Select1 (ActionEvent event){
        String f1 = choiceFarmaco1.getSelectionModel().getSelectedItem().toString();

        if(f1.isEmpty()|| f1.equals("--")){
            anchorFarmaco1.setVisible(true);
        } else{
            anchorFarmaco1.setVisible(false);
        }
    }
    public void Select2 (ActionEvent event){
        String f2= choiceFarmaco2.getSelectionModel().getSelectedItem().toString();

        if(f2.isEmpty() || f2.equals("--")){
            anchorFarmaco2.setVisible(true);
        } else{
            anchorFarmaco2.setVisible(false);
        }
    }
    public void Select3 (ActionEvent event){
        String f3= choiceFarmaco3.getSelectionModel().getSelectedItem().toString();

        if(f3.isEmpty() || f3.equals("--")){
            anchorFarmaco3.setVisible(true);
        }else{
            anchorFarmaco3.setVisible(false);
        }
    }
    public void Select4 (ActionEvent event){
        String f4= choiceFarmaco4.getSelectionModel().getSelectedItem().toString();

        if(f4.isEmpty()|| f4.equals("--")){
            anchorFarmaco4.setVisible(true);
        }else{
            anchorFarmaco4.setVisible(false);
        }
    }
    public void Select5 (ActionEvent event){
        String f5 = choiceFarmaco5.getSelectionModel().getSelectedItem().toString();

        if(f5.isEmpty()|| f5.equals("--")){
            anchorFarmaco5.setVisible(true);
        }else{
            anchorFarmaco5.setVisible(false);
        }
    }
    public void Select6 (ActionEvent event){
        String f6= choiceFarmaco6.getSelectionModel().getSelectedItem().toString();

        if(f6.isEmpty() || f6.equals("--")){
            anchorFarmaco6.setVisible(true);
        } else{
            anchorFarmaco6.setVisible(false);
        }
    }

    public void CheckSistola (KeyEvent eventSistola){
        if(eventSistola.getCharacter().matches("[a-zA-Z]+")){
            eventSistola.consume();
            sistolaField.setStyle("-fx-background-color: red");
        }else{
            sistolaField.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckDiastola (KeyEvent eventDiastola){
        if(eventDiastola.getCharacter().matches("[a-zA-Z]+")){
            eventDiastola.consume();
            diastolaField.setStyle("-fx-background-color: red");
        }else{
            diastolaField.setStyle("-fx-background-color: #6af3ff");
        }
    }

    public void CheckQua1 (KeyEvent eventRamipril){
        if(eventRamipril.getCharacter().matches("[a-zA-Z]+")){
            eventRamipril.consume();
            Qua1.setStyle("-fx-background-color: red");
        }else{
            Qua1.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckQua2(KeyEvent eventAmlodipina){
        if(eventAmlodipina.getCharacter().matches("[a-zA-Z]+")){
            eventAmlodipina.consume();
            Qua2.setStyle("-fx-background-color: red");
        }else{
            Qua2.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckQua3(KeyEvent eventBesilato){
        if(eventBesilato.getCharacter().matches("[a-zA-Z]+")){
            eventBesilato.consume();
            Qua3.setStyle("-fx-background-color: red");
        }else{
            Qua3.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckQua4(KeyEvent eventAmlodipina){
        if(eventAmlodipina.getCharacter().matches("[a-zA-Z]+")){
            eventAmlodipina.consume();
            Qua4.setStyle("-fx-background-color: red");
        }else{
            Qua4.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckQua5(KeyEvent eventBesilato){
        if(eventBesilato.getCharacter().matches("[a-zA-Z]+")){
            eventBesilato.consume();
            Qua5.setStyle("-fx-background-color: red");
        } else{
            Qua5.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckQua6(KeyEvent eventBesilato){
        if(eventBesilato.getCharacter().matches("[a-zA-Z]+")){
            eventBesilato.consume();
            Qua6.setStyle("-fx-background-color: red");
        }else{
            Qua6.setStyle("-fx-background-color: #6af3ff");
        }
    }

    private String getInsertFarmaci() {
        String res = "";
        if(choiceFarmaco1.getValue() != null)
            res += choiceFarmaco1.getValue();
        if(choiceFarmaco2.getValue() != null)
            res += ", " + choiceFarmaco2.getValue();
        if(choiceFarmaco3.getValue() != null)
            res += ", " + choiceFarmaco3.getValue();
        if(choiceFarmaco4.getValue() != null)
            res += ", " + choiceFarmaco4.getValue();
        if(choiceFarmaco5.getValue() != null)
            res += ", " + choiceFarmaco5.getValue();
        if(choiceFarmaco6.getValue() != null)
            res += ", " + choiceFarmaco6.getValue();

        return res;
    }
    private String getInsertQuantita() {
        String res = "";
        if(!Qua1.getText().isEmpty())
            res += Qua1.getText();
        if(!Qua2.getText().isEmpty())
            res += ", " + Qua2.getText();
        if(!Qua3.getText().isEmpty())
            res +=  ", " + Qua3.getText();
        if(!Qua4.getText().isEmpty())
            res +=  ", " + Qua4.getText();
        if(!Qua5.getText().isEmpty())
            res +=  ", " + Qua5.getText();
        if(!Qua6.getText().isEmpty())
            res +=  ", " + Qua6.getText();

        return res;
    }
    private String getInsertIndicazioni(){
        String res = "";
        if(hour1.getValue() != null)
            res += hour1.getValue();
        if(hour2.getValue() != null)
            res += ", " + hour2.getValue();
        if(hour3.getValue() != null)
            res +=  ", " + hour3.getValue();
        if(hour4.getValue() != null)
            res +=  ", " + hour4.getValue();
        if(hour5.getValue() != null)
            res +=  ", " + hour5.getValue();
        if(hour6.getValue() != null)
            res +=  ", " + hour6.getValue();

        return res;
    }

    public void addNewRilevazione() throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException, NumberFormatException {

        PazienteDao pazienteDao = new PazienteDaoImpl();
        RilevazioneDao rilevazioneDao = new RilevazioneDaoImpl();
        Paziente paziente = pazienteDao.getPazienteFromUsername(username);

        if(data.getValue().isAfter(LocalDate.now()) || sistolaField.getText().isEmpty() || diastolaField.getText().isEmpty() || sistolaField.getStyle() == "-fx-background-color: red" ||
                diastolaField.getStyle() == "-fx-background-color: red" || Qua1.getStyle() =="-fx-background-color: red" || Qua2.getStyle() =="-fx-background-color: red" ||
                Qua3.getStyle() =="-fx-background-color: red" || Qua4.getStyle() =="-fx-background-color: red" || Qua5.getStyle() =="-fx-background-color: red" ||
                Qua6.getStyle() =="-fx-background-color: red"){
           //rilevazioni vuote
            // no inserimento
            Alert alert = new Alert(AlertType.ERROR);

            alert.setTitle("Attenzione");
            alert.setHeaderText("");
            alert.setContentText("Controllare che tutti i dati siano stati inseriti correttamente!");

            alert.showAndWait();
        }else{
            //rilevazioni non vuote
            //controllo terapia
            if(checkDataRil(data.getValue().toString())){
                Alert alert = new Alert(AlertType.ERROR);

                alert.setTitle("Attenzione");
                alert.setHeaderText("");
                alert.setContentText("è già presente una rilevazione per la data inserita");

                alert.showAndWait();

                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/PazientiView.fxml"));
                    Parent root = loader.load();

                    Stage stage = new Stage();
                    stage.setScene(new Scene(root));
                    stage.show();

                    Stage currentStage = (Stage) buttonSalvaRilevazione.getScene().getWindow();
                    currentStage.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if(!sistolaField.getText().isEmpty() || !diastolaField.getText().isEmpty()) {
                if (Integer.valueOf(diastolaField.getText()) >= 110 && Integer.valueOf(sistolaField.getText()) >= 180) {
                    Alert alert = new Alert(AlertType.WARNING);

                    alert.setTitle("ATTENZIONE");
                    alert.setHeaderText("");
                    alert.setContentText("AVVERTIRE PRONTO SOCCORSO! ( 118 )");

                    alert.showAndWait();
                }
            }
            if((paziente.getTerapia() != null )? !getInsertFarmaci().equals(paziente.getTerapia().getNomeFarmaci()) || !getInsertQuantita().equals(paziente.getTerapia().getQuantita()) ||
                    !getInsertIndicazioni().equals(paziente.getTerapia().getIndicazioni()) : false ){
                Alert alert  = new Alert(AlertType.WARNING);

                alert.setTitle("Attenzione!");
                alert.setHeaderText("");
                alert.setContentText("Controllare la terapia assegnata dal proprio medico! \n Si e' sicuri di confermare la rilevazione?");

                ButtonType confermaButton = new ButtonType("Conferma");
                ButtonType annullaButton = new ButtonType("Annulla");

                alert.getButtonTypes().setAll(confermaButton, annullaButton);

                alert.showAndWait().ifPresent(response -> {
                    if(response == confermaButton){
                        String idRilevazione = paziente.getId() + paziente.getNome().substring(0,3) + paziente.getCognome().substring(0,3) + data.getValue();
                        try {
                            rilevazioneDao.createRilevazione(idRilevazione, Integer.parseInt(diastolaField.getText()),
                                    Integer.parseInt(sistolaField.getText()), data.getValue().toString(), sintomiArea.getText(), paziente.getId(), getInsertFarmaci(), getInsertQuantita(), getInsertIndicazioni());
                        } catch (SQLException e) {
                            throw new RuntimeException(e);
                        }

                        try {
                            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/PazientiView.fxml"));
                            Parent root = loader.load();

                            Stage stage = new Stage();
                            stage.setScene(new Scene(root));
                            stage.show();

                            Stage currentStage = (Stage) buttonSalvaRilevazione.getScene().getWindow();
                            currentStage.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        alert.close();
                    }else{
                        alert.close();
                    }
                });
            }else{
                String idRilevazione = paziente.getId() + paziente.getNome().substring(0,3) + paziente.getCognome().substring(0,3) + data.getValue();
                rilevazioneDao.createRilevazione(idRilevazione,Integer.parseInt(diastolaField.getText()),
                        Integer.parseInt(sistolaField.getText()), data.getValue().toString(), sintomiArea.getText(), paziente.getId(), getInsertFarmaci(), getInsertQuantita(), getInsertIndicazioni());

                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/PazientiView.fxml"));
                    Parent root = loader.load();

                    Stage stage = new Stage();
                    stage.setScene(new Scene(root));
                    stage.show();

                    Stage currentStage = (Stage) buttonSalvaRilevazione.getScene().getWindow();
                    currentStage.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    boolean checkDataRil(String data) throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {
        //devo verificare che non esistano altre rilevazioni con quella data
        //se esiste restituisce true altrimenti false
        RilevazioneDao rilevazioneDao = new RilevazioneDaoImpl();

        return rilevazioneDao.checkRilevazioneFromData(data);
    }

    public void returnWindow(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/PazientiView.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            Stage currentStage = (Stage) annullaButton.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
