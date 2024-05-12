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
import java.util.Arrays;
import java.util.ResourceBundle;

public class ModificaRilevazioneController implements Initializable {

    public TextField sistolaField;
    public TextField diastolaField;
    public TextArea sintomiArea;
    public Label DateLabel;
    public TextField Qua1;
    public TextField Qua2;
    public TextField Qua3;
    public TextField Qua4;
    public TextField Qua5;
    public TextField Qua6;
    public ChoiceBox<String> hour1;
    public ChoiceBox<String> hour2;
    public ChoiceBox<String> hour3;
    public ChoiceBox<String> hour4;
    public ChoiceBox<String> hour5;
    public ChoiceBox<String> hour6;
    public ComboBox choiceFarmaco1;
    public ComboBox choiceFarmaco2;
    public ComboBox choiceFarmaco3;
    public ComboBox choiceFarmaco4;
    public ComboBox choiceFarmaco5;
    public ComboBox choiceFarmaco6;
    public AnchorPane anchorFarmaco1;
    public AnchorPane anchorFarmaco2;
    public AnchorPane anchorFarmaco3;
    public AnchorPane anchorFarmaco4;
    public AnchorPane anchorFarmaco5;
    public AnchorPane anchorFarmaco6;
    public Label emailLabel;
    public Button buttonSalvaRilevazione, annullaButton;
    String[] farmaciPrima = new String[6];
    String[] Listfarmaci = PazientiViewController.getInstance().getListfarmaci().split(",\\s*");
    String[] quantitaPrima = new String[6];
    String[] Listquantita = PazientiViewController.getInstance().getListquantita().split(",\\s*");
    String[] Indicazioni = new String[6];
    String[] indicazioniPrima = PazientiViewController.getInstance().getIndicazioniPrima().split(",\\s*");

    public String date = PazientiViewController.getInstance().getDataSelect();
    public final String[] hour = {"nessuna indicazione", "a digiuno", "prima di mangiare","dopo mangiato", "prima di colazione", "dopo colazione", "prima di pranzo", "dopo pranzo", "prima di cena", "dopo cena"};

    public void initialize(URL url, ResourceBundle rb){

        diastolaField.setText(PazientiViewController.getInstance().getDiastolaPrima());
        sistolaField.setText(PazientiViewController.getInstance().getSistolaPrima());
        sintomiArea.setText(PazientiViewController.getInstance().getSintomiPrima());

        setUserName(LoginController.getInstance().username());

        //inizializzo datapicker con la data corrente
        DateLabel.setText(date);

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

        Arrays.fill(farmaciPrima, "--");
        for(int i = 0; i < Math.min(Listfarmaci.length, farmaciPrima.length); i++){
            farmaciPrima[i] = Listfarmaci[i];
        }
        choiceFarmaco1.setValue((farmaciPrima[0].equals("--")? null: farmaciPrima[0]));
        choiceFarmaco2.setValue((farmaciPrima[1].equals("--")? null: farmaciPrima[1]));
        choiceFarmaco3.setValue((farmaciPrima[2].equals("--")? null: farmaciPrima[2]));
        choiceFarmaco4.setValue((farmaciPrima[3].equals("--")? null: farmaciPrima[3]));
        choiceFarmaco5.setValue((farmaciPrima[4].equals("--")? null: farmaciPrima[4]));
        choiceFarmaco6.setValue((farmaciPrima[5].equals("--")? null: farmaciPrima[5]));


        if(farmaciPrima[0] != "--"){
            anchorFarmaco1.setVisible(false);
        }
        if(farmaciPrima[1] !="--"){
            anchorFarmaco2.setVisible(false);
        }
        if(farmaciPrima[2] != "--"){
            anchorFarmaco3.setVisible(false);
        }
        if(farmaciPrima[3] !="--"){
            anchorFarmaco4.setVisible(false);
        }
        if(farmaciPrima[4] !="--"){
            anchorFarmaco5.setVisible(false);
        }
        if(farmaciPrima[5] != "--"){
            anchorFarmaco6.setVisible(false);
        }

        Arrays.fill(quantitaPrima, "0");
        for(int i = 0; i < Math.min(Listquantita.length, quantitaPrima.length); i++){
            quantitaPrima[i] = Listquantita[i];
        }
        Qua1.setText((quantitaPrima[0].equals("0")? "": quantitaPrima[0]));
        Qua2.setText((quantitaPrima[1].equals("0")? "": quantitaPrima[1]));
        Qua3.setText((quantitaPrima[2].equals("0")? "": quantitaPrima[2]));
        Qua4.setText((quantitaPrima[3].equals("0")? "": quantitaPrima[3]));
        Qua5.setText((quantitaPrima[4].equals("0")? "": quantitaPrima[4]));
        Qua6.setText((quantitaPrima[5].equals("0")? "": quantitaPrima[5]));

        Arrays.fill(Indicazioni, "nessuna indicazione");
        for(int i = 0; i < Math.min(Indicazioni.length, indicazioniPrima.length); i++){
            Indicazioni[i] = indicazioniPrima[i];
        }
        hour1.setValue((Indicazioni[0].equals("nessuna indicazione")? null: Indicazioni[0]));
        hour2.setValue((Indicazioni[1].equals("nessuna indicazione")? null: Indicazioni[1]));
        hour3.setValue((Indicazioni[2].equals("nessuna indicazione")? null: Indicazioni[2]));
        hour4.setValue((Indicazioni[3].equals("nessuna indicazione")? null: Indicazioni[3]));
        hour5.setValue((Indicazioni[4].equals("nessuna indicazione")? null: Indicazioni[4]));
        hour6.setValue((Indicazioni[5].equals("nessuna indicazione")? null: Indicazioni[5]));

        setDate(date);
    }

    public void setDate(String giorno){
        this.DateLabel.setText(giorno);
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

    public void addNewRilevazione() throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException {

        PazienteDao pazienteDao = new PazienteDaoImpl();
        RilevazioneDao rilevazioneDao = new RilevazioneDaoImpl();
        String username = LoginController.getInstance().username();
        Paziente paziente = pazienteDao.getPazienteFromUsername(username);

        //controllo validità rilevazione
        if(sistolaField.getText().isEmpty() || diastolaField.getText().isEmpty() || sistolaField.getStyle()== "-fx-background-color: red" ||
                diastolaField.getStyle() == "-fx-background-color: red" || Qua1.getStyle()=="-fx-background-color: red" || Qua2.getStyle()=="-fx-background-color: red" ||
                Qua3.getStyle()=="-fx-background-color: red" || Qua4.getStyle()=="-fx-background-color: red" || Qua5.getStyle()=="-fx-background-color: red" ||
                Qua6.getStyle()=="-fx-background-color: red"){
            Alert alert = new Alert(AlertType.ERROR);

            alert.setTitle("Attenzione");
            alert.setHeaderText("");
            alert.setContentText("controllare che tutti i dati siano stati inseriti correttamente!");

            alert.showAndWait();
        }else if(Integer.parseInt(diastolaField.getText()) >= 110 && Integer.parseInt(sistolaField.getText()) >= 180){
            Alert alert = new Alert(AlertType.WARNING);

            alert.setTitle("ATTENZIONE");
            alert.setHeaderText("");
            alert.setContentText("AVVERTIRE PRONTO SOCCORSO! (118)");

            alert.showAndWait();
        }
        if((paziente.getTerapia() != null ) ? !getInsertFarmaci().equals(paziente.getTerapia().getNomeFarmaci()) || !getInsertQuantita().equals(paziente.getTerapia().getQuantita()) ||
                !getInsertIndicazioni().equals(paziente.getTerapia().getIndicazioni()) : false ){
            Alert alert  = new Alert(AlertType.WARNING);

            alert.setTitle("Attenzione!");
            alert.setHeaderText("");
            alert.setContentText("controllare la terapia assegnata dal proprio medico! \n Si e' sicuri di confermare la rilevazione?");

            ButtonType confermaButton = new ButtonType("Conferma");
            ButtonType annullaButton = new ButtonType("Annulla");

            alert.getButtonTypes().setAll(confermaButton, annullaButton);

            alert.showAndWait().ifPresent(response -> {
                if(response == confermaButton){
                    String idRilevazione = paziente.getId() + paziente.getNome().substring(0,3) + paziente.getCognome().substring(0,3) + DateLabel.getText();
                    try {
                        rilevazioneDao.deleteRilevazione(date);

                        rilevazioneDao.createRilevazione(idRilevazione, Integer.parseInt(diastolaField.getText()),
                                Integer.parseInt(sistolaField.getText()), DateLabel.getText(), sintomiArea.getText(), paziente.getId(), getInsertFarmaci(), getInsertQuantita(), getInsertIndicazioni());
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }

                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/PazientiView.fxml"));
                        Parent root = loader.load();

                        Stage stage = new Stage();
                        stage.setScene(new Scene(root));
                        stage.setResizable(false);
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
            String idRilevazione = paziente.getId() + paziente.getNome().substring(0,3) + paziente.getCognome().substring(0,3) + DateLabel.getText();

            rilevazioneDao.deleteRilevazione(date);

            rilevazioneDao.createRilevazione(idRilevazione,Integer.parseInt(diastolaField.getText()),
                    Integer.parseInt(sistolaField.getText()), DateLabel.getText(), sintomiArea.getText(), paziente.getId(), getInsertFarmaci(), getInsertQuantita(), getInsertIndicazioni());

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/PazientiView.fxml"));
                Parent root = loader.load();

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setResizable(false);
                stage.show();

                Stage currentStage = (Stage) buttonSalvaRilevazione.getScene().getWindow();
                currentStage.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public void returnWindow(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Pazienti/PazientiView.fxml"));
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
