package com.example.progettoing2023.Controller;

import com.example.progettoing2023.Model.Dao.FarmacoDao;
import com.example.progettoing2023.Model.Dao.TerapiaDao;
import com.example.progettoing2023.Model.DaoImpl.FarmacoDaoImpl;

import com.example.progettoing2023.Model.DaoImpl.TerapiaDaoImpl;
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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.ResourceBundle;

public class ModTerController implements Initializable {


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
    public Button buttonSalvaTerapia, annullaButton;
    public Label dataInizio;
    public LocalDate dateFine;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public DatePicker dataFine;
    String[] farmaciPrima = new String[6];
    String[] Listfarmaci = StoricoTerapieController.getInstance().getListfarmaci().split(",\\s*");
    String[] quantitaPrima = new String[6];
    String[] Listquantita = StoricoTerapieController.getInstance().getListquantita().split(",\\s*");
    String[] specifichePrima = new String[6];
    String[] Listspecifiche = StoricoTerapieController.getInstance().getListindicazioni().split(",\\s*");
    public final String[] hour = {"nessuna indicazione", "a digiuno", "prima di mangiare","dopo mangiato", "prima di colazione", "dopo colazione", "prima di pranzo", "dopo pranzo", "prima di cena", "dopo cena"};
    public String idPaziente = MediciViewController.getInstance().PazienteSele();

    public void initialize(URL url, ResourceBundle rb){

        dateFine = LocalDate.parse(StoricoTerapieController.getInstance().dataFineText, formatter);
        dataFine.setValue(dateFine);

        dataInizio.setText(StoricoTerapieController.getInstance().getDataInizio());

        setUserName(LoginController.getInstance().username());

        //inizializzazione lista indicazione di assunzione
        hour1.getItems().addAll(hour);
        hour2.getItems().addAll(hour);
        hour3.getItems().addAll(hour);
        hour4.getItems().addAll(hour);
        hour5.getItems().addAll(hour);
        hour6.getItems().addAll(hour);

        Arrays.fill(specifichePrima, "nessuna indicazione");
        for(int i = 0; i < Math.min(Listspecifiche.length, specifichePrima.length); i++){
            specifichePrima[i] = Listspecifiche[i];
        }
        hour1.setValue((specifichePrima[0].equals("nessuna indicazione")? null: specifichePrima[0]));
        hour2.setValue((specifichePrima[1].equals("nessuna indicazione")? null: specifichePrima[1]));
        hour3.setValue((specifichePrima[2].equals("nessuna indicazione")? null: specifichePrima[2]));
        hour4.setValue((specifichePrima[3].equals("nessuna indicazione")? null: specifichePrima[3]));
        hour5.setValue((specifichePrima[4].equals("nessuna indicazione")? null: specifichePrima[4]));
        hour6.setValue((specifichePrima[5].equals("nessuna indicazione")? null: specifichePrima[5]));

        //inizializzazione farmaci disponibili
        ObservableList<String> farmaci;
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

        //setto i farmaci inseriti precedentemente
        Arrays.fill(farmaciPrima, "--");
        for(int i = 0; i < Math.min(Listfarmaci.length, farmaciPrima.length); i++) {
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
    public void CheckQua1 (KeyEvent eventRamipril){
        if(eventRamipril.getCharacter().matches("[^\\e\t\r\\d+$]")){
            eventRamipril.consume();
            Qua1.setStyle("-fx-background-color: red");
        }else{
            Qua1.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckQua2(KeyEvent eventAmlodipina){
        if(eventAmlodipina.getCharacter().matches("[^\\e\t\r\\d+$]")){
            eventAmlodipina.consume();
            Qua2.setStyle("-fx-background-color: red");
        }else{
            Qua2.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckQua3(KeyEvent eventBesilato){
        if(eventBesilato.getCharacter().matches("[^\\e\t\r\\d+$]")){
            eventBesilato.consume();
            Qua3.setStyle("-fx-background-color: red");
        }else{
            Qua3.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckQua4(KeyEvent eventAmlodipina){
        if(eventAmlodipina.getCharacter().matches("[^\\e\t\r\\d+$]")){
            eventAmlodipina.consume();
            Qua4.setStyle("-fx-background-color: red");
        }else{
            Qua4.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckQua5(KeyEvent eventBesilato){
        if(eventBesilato.getCharacter().matches("[^\\e\t\r\\d+$]")){
            eventBesilato.consume();
            Qua5.setStyle("-fx-background-color: red");
        } else{
            Qua5.setStyle("-fx-background-color: #6af3ff");
        }
    }
    public void CheckQua6(KeyEvent eventBesilato){
        if(eventBesilato.getCharacter().matches("[^\\e\t\r\\d+$]")){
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

    public void addNewTerapia() throws SQLException {

        String username = LoginController.getInstance().username();
        TerapiaDao terapiaDao = new TerapiaDaoImpl();

        //controllo che la terapia sia compilata correttamente
        if(dataFine.getValue().compareTo(LocalDate.now()) < 0 || dataFine.getValue().toString().compareTo(dataInizio.getText()) < 0 || getInsertFarmaci().isEmpty()
                || getInsertQuantita().isEmpty() || Qua1.getStyle()=="-fx-background-color: red" || Qua2.getStyle()=="-fx-background-color: red" ||
                Qua3.getStyle()=="-fx-background-color: red" || Qua4.getStyle()=="-fx-background-color: red" || Qua5.getStyle()=="-fx-background-color: red" ||
                Qua6.getStyle()=="-fx-background-color: red"){

            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Attenzione");
            alert.setHeaderText(null);
            alert.setContentText("Controllare che tutti i campi siano stati compilati!");

            alert.showAndWait();
        }else{
            terapiaDao.deleteTerapia(dataInizio.getText());

            String idTerapia = "" + dataInizio.getText().substring(0, 3) + dataFine.getValue().toString().substring(0, 3) + username.substring(0, 3) + LocalDateTime.now();

            terapiaDao.createTerapia(idPaziente, idTerapia, getInsertFarmaci(), dataInizio.getText(), dataFine.getValue().toString(), getInsertQuantita(), getInsertIndicazioni(), false);

            Stage currentStage = (Stage) buttonSalvaTerapia.getScene().getWindow();
            currentStage.close();
        }
    }

    public void returnWindow(){
        Stage currentStage = (Stage) annullaButton.getScene().getWindow();
        currentStage.close();
    }



}
