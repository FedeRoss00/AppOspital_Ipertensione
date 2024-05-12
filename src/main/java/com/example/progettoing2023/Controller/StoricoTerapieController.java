package com.example.progettoing2023.Controller;

import com.example.progettoing2023.Model.Dao.PazienteDao;
import com.example.progettoing2023.Model.Dao.TerapiaDao;
import com.example.progettoing2023.Model.DaoImpl.PazienteDaoImpl;
import com.example.progettoing2023.Model.DaoImpl.TerapiaDaoImpl;
import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Terapia;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.*;


public class StoricoTerapieController implements Initializable{

    public TableView<Terapia> tableTerapia;

    public TableColumn<Terapia, String> farmaci;
    public TableColumn<Terapia, String> dataInizio;
    public TableColumn<Terapia, String> dataFine;
    public TableColumn<Terapia, String> quantita;
    public TableColumn<Terapia, String> indicazioni;
    public TableView<Terapia> tableTerapiaSupp;
    public TableColumn<Terapia, String> farmaciSupp;
    public TableColumn<Terapia, String> dataInizioSupp;
    public TableColumn<Terapia, String> dataFineSupp;
    public TableColumn<Terapia, String> indicazioniSupp;

    String idPaziente = MediciViewController.getInstance().PazienteSele();
    TerapiaDao  terapiaDao = new TerapiaDaoImpl();
    ObservableList<Terapia> listTerapie;
    ObservableList<Terapia> listTerapieSupp;
    public String dataInizioText;
    public String dataFineText;
    public String Listfarmaci;
    public String Listquantita;
    public  String Listindicazioni;
    public static StoricoTerapieController instance;

    public StoricoTerapieController(){
        instance = this;
    }
    public static StoricoTerapieController getInstance(){
        return instance;
    }
    public String getDataInizio(){return dataInizioText;}
    public String getDataFine(){return dataFineText;}
    public String getListfarmaci(){return Listfarmaci;}
    public String getListquantita(){return Listquantita;}
    public String getListindicazioni(){return Listindicazioni;}

    public void initialize(URL location, ResourceBundle resources) {

        //tabella terapie ipertensive
        farmaci.setCellValueFactory(cellData -> cellData.getValue().getFarmaciProperty());
        dataInizio.setCellValueFactory(cellData -> cellData.getValue().getDataInizioProperty());
        dataFine.setCellValueFactory(cellData -> cellData.getValue().getDataFineProperty());
        quantita.setCellValueFactory(cellData -> cellData.getValue().getQuantitaProperty());
        indicazioni.setCellValueFactory(cellData -> cellData.getValue().getIndicazioniProperty());

        //tabella terapie supplementari
        farmaciSupp.setCellValueFactory(cellData -> cellData.getValue().getFarmaciProperty());
        dataInizioSupp.setCellValueFactory(cellData -> cellData.getValue().getDataInizioProperty());
        dataFineSupp.setCellValueFactory(cellData -> cellData.getValue().getDataFineProperty());
        indicazioniSupp.setCellValueFactory(cellData -> cellData.getValue().getIndicazioniProperty());

        //inizializzazione tabella terapie ipertensive
        try {
            listTerapie = FXCollections.observableArrayList(terapiaDao.getAllTerapie(idPaziente));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        Collections.reverse(listTerapie);
        tableTerapia.setItems(listTerapie);

        //inizializzazione tabella terapie supplementari
        try {
            listTerapieSupp = FXCollections.observableArrayList(terapiaDao.getAllTerapieSupp(idPaziente));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        tableTerapiaSupp.setItems(listTerapieSupp);

        //azioni sulla tabella delle terapie ipertensive
        tableTerapia.setOnMouseClicked(event -> {
            PazienteDao pazienteDao = new PazienteDaoImpl();
            Terapia terapia = null;
            try {
                terapia = pazienteDao.getPazienteFromId(idPaziente).getTerapia();
            } catch (SQLException | NullDoseException | NullStringException | NullDailyFrequenceException e) {
                throw new RuntimeException(e);
            }

            if (event.getClickCount() == 2 && !tableTerapia.getSelectionModel().isEmpty()) {
                // La riga è stata cliccata una volta e non è vuota
                Terapia selectedTerapia = tableTerapia.getSelectionModel().getSelectedItem();

                dataInizioText = selectedTerapia.getDataInizio();
                dataFineText = selectedTerapia.getDataFine();
                Listfarmaci = selectedTerapia.getNomeFarmaci();
                Listquantita = selectedTerapia.getQuantita();
                Listindicazioni = selectedTerapia.getIndicazioni();

                try {
                    terapiaDao.modificaTerapia(terapia);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                try {
                    //cambiare pagina a modifica terapie
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Medici/ModTerapia.fxml"));
                    Parent root = loader.load();

                    Stage stage = new Stage();
                    stage.setScene(new Scene(root));
                    stage.setResizable(false);
                    stage.show();

                    Stage currentStage = (Stage) tableTerapia.getScene().getWindow();
                    currentStage.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });


    }


}
