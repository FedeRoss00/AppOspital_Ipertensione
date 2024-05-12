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
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class RevisionePazientiController implements Initializable{
    //elementi javafx
    public AnchorPane LayerPane,LeftPane;
    public Button LogOutButton, newTerapia, Refresh, HP, SaveButton, buttonTerapie;
    public CategoryAxis xAxisT, xAxisW, xAxisM, xAxisY;
    public ComboBox choicePazienti;
    public CheckBox week, month, year;
    public ChoiceBox Choicegg;
    public ImageView menu;
    public Label emailLabel, MediaRilevazioni, InfoPaziente;
    public LineChart lineChartTodo, lineChartWeek, lineChartMonth, lineChartYear;
    public NumberAxis yAxisT, yAxisW, yAxisM, yAxisY;
    public TextArea TextPP, TextUP, TextFR;

    //variabili globali
    public int[] mediaT = new int[2];
    public int[] mediaW = new int[2];
    public int[] mediaM = new int[2];
    public int[] mediaY = new int[2];
    public String idPazienteSelezionato = MediciViewController.getInstance().PazienteSele();
    public ObservableList<CheckBox> checkboxList= FXCollections.observableArrayList();
    public ObservableList<String> gg = FXCollections.observableArrayList();

    public void initialize(URL location, ResourceBundle resources) {

        checkboxList.addAll(week, month, year);

        gg.add("nell'ultima settimana");
        gg.add("nell'ultimo mese");
        gg.add("nell'ultimo anno");
        gg.add("visione sommaria");
        Choicegg.setItems(gg);

        setUserName(LoginController.getInstance().username());

        LayerPane.setVisible(false);

        FadeTransition fadeTransition= new FadeTransition(Duration.seconds(0.15), LayerPane);
        fadeTransition.setFromValue(1);
        fadeTransition.setToValue(0);
        fadeTransition.play();

        TranslateTransition translateTransition= new TranslateTransition(Duration.seconds(0.15), LeftPane);
        translateTransition.setByX(-600);
        translateTransition.play();

        menu.setOnMouseClicked(event -> {
            LayerPane.setVisible(true);

            FadeTransition fadeTransition1= new FadeTransition(Duration.seconds(0.15), LayerPane);
            fadeTransition1.setToValue(0);
            fadeTransition1.setToValue(0.15);
            fadeTransition1.play();

            TranslateTransition translateTransition1= new TranslateTransition(Duration.seconds(0.15), LeftPane);
            translateTransition1.setByX(+600);
            translateTransition1.play();
        });

        LayerPane.setOnMouseClicked(event -> {
            FadeTransition fadeTransition1= new FadeTransition(Duration.seconds(0.15), LayerPane);
            fadeTransition1.setToValue(0.15);
            fadeTransition1.setToValue(0);
            fadeTransition1.play();

            fadeTransition1.setOnFinished(event1 -> {
                LayerPane.setVisible(false);
            });

            TranslateTransition translateTransition1= new TranslateTransition(Duration.seconds(0.15), LeftPane);
            translateTransition1.setByX(-600);
            translateTransition1.play();
        });

        PazienteDao pazienteDao = new PazienteDaoImpl();
        ObservableList<String> pazienti = FXCollections.observableArrayList();
        try {
            List<Paziente> pazientiList = pazienteDao.getAllPazienti();
            for(Paziente p: pazientiList)
                pazienti.add(p + " | " + p.getCognome() + " " + p.getNome());
        } catch (SQLException | NullDoseException | NullStringException | NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }
        choicePazienti.setItems(pazienti);

        try {
            mediaW = inizializeGraphWeek();
            mediaY = inizializeGraphYear();
            mediaM = inizializeGraphMonth();
            mediaT = inizializeGraphTodo();
        } catch (NullDoseException e) {
            throw new RuntimeException(e);
        } catch (NullStringException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }

        try {
            getMedia(mediaM, mediaT, mediaY, mediaW);
        } catch (NullDoseException e) {
            throw new RuntimeException(e);
        } catch (NullStringException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }

        PazienteDao pazienteD = new PazienteDaoImpl();
        try {
            InfoPaziente.setText(pazienteD.getDatiPaziente(idPazienteSelezionato));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(InfoPaziente.getText().isEmpty()){
            TextPP.setVisible(true);
            TextFR.setVisible(true);
            TextUP.setVisible(true);
            InfoPaziente.setVisible(false);

            SaveButton.setVisible(true);
        }else{
            TextPP.setVisible(false);
            TextFR.setVisible(false);
            TextUP.setVisible(false);
            InfoPaziente.setVisible(true);
            SaveButton.setVisible(false);
        }if(TextPP.isVisible() || TextFR.isVisible() || TextUP.isVisible()){
            InfoPaziente.setVisible(false);
            SaveButton.setVisible(true);
        }
    }

    public void InsertInfo(){
        TextPP.setVisible(true);
        TextFR.setVisible(true);
        TextUP.setVisible(true);
        InfoPaziente.setVisible(false);
        SaveButton.setVisible(true);
    }
    public void SaveInfo() throws SQLException {
        String user= LoginController.getInstance().username();
        PazienteDao pazienteDao = new PazienteDaoImpl();

        String Info = "Info "+ idPazienteSelezionato + "\nPatologie Pregresse: "+TextPP.getText()+ "\nFattori di Rischio: "+TextFR.getText()
                +"\nUlteriori Patologie: "+TextUP.getText();
        InfoPaziente.setText(Info);

        pazienteDao.inserisciDatiPaziente(idPazienteSelezionato, user, TextFR.getText(), TextPP.getText(), TextUP.getText());

        SaveButton.setVisible(false);
        TextPP.setVisible(false);
        TextFR.setVisible(false);
        TextUP.setVisible(false);
        InfoPaziente.setVisible(true);
    }
    public void LogOut(){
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
    public void newTerapia(){
        if(!checkDataTerapia()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Attenzione");
            alert.setHeaderText(null);
            alert.setContentText("una terapia è gia attiva per il paziente " + idPazienteSelezionato);

            alert.showAndWait();
        }else{
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Medici/NuovaTerapia.fxml"));
                Parent root = loader.load();

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setResizable(false);
                stage.show();

                // Chiudi la finestra corrente
                Stage currentStage = (Stage) newTerapia.getScene().getWindow();
                currentStage.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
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
    public void setUserName(String user){
        this.emailLabel.setText("Welcome, " + user);
    }
    public void SelectPaziente (){
        MediciViewController.getInstance().idPazienteSelezionato = choicePazienti.getSelectionModel().getSelectedItem().toString().split(" | ")[0];

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Medici/RevisionePaziente.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.show();

            Stage currentStage = (Stage) choicePazienti.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    public void TerapieStory (ActionEvent event){
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/progettoing2023/Medici/StoricoTerapie.fxml"));
                Parent root = loader.load();

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setResizable(false);
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }
    }
    private int[] inizializeGraphTodo() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException{
        int sumD = 0;
        int sumS = 0;
        int[] media= new int[2];
        RilevazioneDao rilevazioneDao = new RilevazioneDaoImpl();
        List<Rilevazione> listT = rilevazioneDao.getAllRilevazioni(idPazienteSelezionato);

      List<String> giorni = new ArrayList<>();
      List<Integer> sistola = new ArrayList<>();
      List<Integer> diastola = new ArrayList<>();

      listT.forEach(rilevazione -> {
          giorni.add(rilevazione.getGiorno().get());
          sistola.add(rilevazione.getSist().getValue());
          diastola.add(rilevazione.getDiast().getValue());
      });

      for(int i = 0; i < giorni.toArray().length; i++){
          if(sistola.get(i) >= 140 && sistola.get(i) <= 149 && diastola.get(i) >= 90 && diastola.get(i) <= 94 ){
              Alert alert = new Alert(Alert.AlertType.WARNING);

              alert.setTitle("Attenzione");
              alert.setHeaderText("");
              alert.setContentText("rilevata ipertensione di Grado 1 borderline! \n Rilevazione effettuata il: "+giorni.get(i));

              alert.showAndWait();
          }if(sistola.get(i) >= 150 && sistola.get(i) <= 159 && diastola.get(i) >= 95 && diastola.get(i) <= 99 ){
              Alert alert = new Alert(Alert.AlertType.WARNING);

              alert.setTitle("Attenzione");
              alert.setHeaderText("");
              alert.setContentText("rilevata ipertensione di Grado 1 lieve! \n Rilevazione effettuata il: "+giorni.get(i));

              alert.showAndWait();
          }if(sistola.get(i) >= 160 && sistola.get(i) <= 179 && diastola.get(i) >= 100 && diastola.get(i) <= 109 ){
              Alert alert = new Alert(Alert.AlertType.WARNING);

              alert.setTitle("Attenzione");
              alert.setHeaderText("");
              alert.setContentText("rilevata ipertensione di Grado 2 moderata! \n Rilevazione effettuata il: "+giorni.get(i));

              alert.showAndWait();
          }if(sistola.get(i) >= 180 && diastola.get(i) >= 110 ){
              Alert alert = new Alert(Alert.AlertType.WARNING);

              alert.setTitle("Attenzione");
              alert.setHeaderText("");
              alert.setContentText("rilevata ipertensione di Grado 3 grave! \n Rilevazione effettuata il: "+giorni.get(i));

              alert.showAndWait();
          }if(sistola.get(i) >= 140 && sistola.get(i) <= 149 && diastola.get(i) <= 90 ){
              Alert alert = new Alert(Alert.AlertType.WARNING);

              alert.setTitle("Attenzione");
              alert.setHeaderText("");
              alert.setContentText("rilevata ipertensione sistolica isolata borderline! \n Rilevazione effettuata il: "+giorni.get(i));

              alert.showAndWait();
          }if(sistola.get(i) >= 150 && diastola.get(i) <= 90){
              Alert alert = new Alert(Alert.AlertType.WARNING);

              alert.setTitle("Attenzione");
              alert.setHeaderText("");
              alert.setContentText("rilevata ipertensione sistolica isolata! \n Rilevazione effettuata il: "+giorni.get(i));

              alert.showAndWait();
          }
      }

      XYChart.Series seriesSisT= new XYChart.Series<>();
      seriesSisT.setName("Sistola");
      XYChart.Series seriesDiaT= new XYChart.Series<>();
      seriesDiaT.setName("Diastola");

      for(int i = 0; i < giorni.toArray().length; i++){
          seriesSisT.getData().add(new XYChart.Data(giorni.get(i), sistola.get(i)));
          seriesDiaT.getData().add(new XYChart.Data(giorni.get(i), diastola.get(i)));

          sumD = sumD + diastola.get(i);
          sumS = sumS + sistola.get(i);
      }

      lineChartTodo.getData().addAll(seriesSisT,seriesDiaT);
      if(giorni.toArray().length != 0){
          media[0]= sumS/giorni.toArray().length;
          media[1]= sumD/giorni.toArray().length;
      }else{
          media[0]= 0;
          media[1]= 0;
      }

      return media;
    }
    private int[] inizializeGraphWeek() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {
        int sumD = 0;
        int sumS = 0;
        int selezione = 0;
        int[] media= new int[2];

        RilevazioneDao rilevazioneDao = new RilevazioneDaoImpl();
        List<Rilevazione> listW = rilevazioneDao.getAllRilevazioni(idPazienteSelezionato);


        List<String> giorni = new ArrayList<>();
        List<Integer> sistola = new ArrayList<>();
        List<Integer> diastola = new ArrayList<>();

        listW.forEach(rilevazione -> {
            giorni.add(rilevazione.getGiorno().get());
            sistola.add(rilevazione.getSist().getValue());
            diastola.add(rilevazione.getDiast().getValue());
        });

        XYChart.Series seriesSisW= new XYChart.Series<>();
        seriesSisW.setName("Sistola");
        XYChart.Series seriesDiaW= new XYChart.Series<>();
        seriesDiaW.setName("Diastola");

        if(giorni.toArray().length > 7){
            selezione= 7;
            for(int i = giorni.toArray().length-7; i < giorni.toArray().length; i++){
                seriesSisW.getData().add(new XYChart.Data(giorni.get(i), sistola.get(i)));
                seriesDiaW.getData().add(new XYChart.Data(giorni.get(i), diastola.get(i)));

                sumD = sumD + diastola.get(i);
                sumS = sumS + sistola.get(i);
            }
        }else{
            selezione = giorni.toArray().length;
            for(int i = 0; i < selezione; i++){
                seriesSisW.getData().add(new XYChart.Data(giorni.get(i), sistola.get(i)));
                seriesDiaW.getData().add(new XYChart.Data(giorni.get(i), diastola.get(i)));

                sumD = sumD + diastola.get(i);
                sumS = sumS + sistola.get(i);
            }
        }

        if(selezione != 0){
            media[0]= sumS/selezione;
            media[1]= sumD/selezione;
        }else{
            media[0]= 0;
            media[1]= 0;
        }

        lineChartWeek.getData().addAll(seriesSisW,seriesDiaW);
        return media;
    }
    private int[] inizializeGraphMonth() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {
        int sumD = 0;
        int sumS = 0;
        int selezione = 0;
        int[] media= new int[2];

        RilevazioneDao rilevazioneDao = new RilevazioneDaoImpl();
        List<Rilevazione> listM = rilevazioneDao.getAllRilevazioni(idPazienteSelezionato);

        List<String> giorni = new ArrayList<>();
        List<Integer> sistola = new ArrayList<>();
        List<Integer> diastola = new ArrayList<>();

        listM.forEach(rilevazione -> {
            giorni.add(rilevazione.getGiorno().get());
            sistola.add(rilevazione.getSist().getValue());
            diastola.add(rilevazione.getDiast().getValue());
        });

        XYChart.Series seriesSisM= new XYChart.Series<>();
        seriesSisM.setName("Sistola");
        XYChart.Series seriesDiaM= new XYChart.Series<>();
        seriesDiaM.setName("Diastola");

        if(giorni.toArray().length > 30){
            selezione = 30;
            for(int i = giorni.toArray().length-30; i < giorni.toArray().length; i++){
                seriesSisM.getData().add(new XYChart.Data(giorni.get(i), sistola.get(i)));
                seriesDiaM.getData().add(new XYChart.Data(giorni.get(i), diastola.get(i)));

                sumD = sumD + diastola.get(i);
                sumS = sumS + sistola.get(i);
            }
        }else{
            selezione = giorni.toArray().length;
            for(int i = 0; i < giorni.toArray().length; i++){
                seriesSisM.getData().add(new XYChart.Data(giorni.get(i), sistola.get(i)));
                seriesDiaM.getData().add(new XYChart.Data(giorni.get(i), diastola.get(i)));

                sumD = sumD + diastola.get(i);
                sumS = sumS + sistola.get(i);
            }
        }

        if(selezione != 0){
            media[0]= sumS/selezione;
            media[1]= sumD/selezione;
        }else{
            media[0]= 0;
            media[1]= 0;
        }

        lineChartMonth.getData().addAll(seriesSisM,seriesDiaM);
        return media;
    }
    private int[] inizializeGraphYear() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {

        int sumD = 0;
        int sumS = 0;
        int selezione = 0;
        int[] media= new int[2];

        RilevazioneDao rilevazioneDao = new RilevazioneDaoImpl();
        List<Rilevazione> listY = rilevazioneDao.getAllRilevazioni(idPazienteSelezionato);

        List<String> giorni = new ArrayList<>();
        List<Integer> sistola = new ArrayList<>();
        List<Integer> diastola = new ArrayList<>();

        listY.forEach(rilevazione -> {
            giorni.add(rilevazione.getGiorno().get());
            sistola.add(rilevazione.getSist().getValue());
            diastola.add(rilevazione.getDiast().getValue());
        });

        XYChart.Series seriesSisY= new XYChart.Series<>();
        seriesSisY.setName("Sistola");
        XYChart.Series seriesDiaY= new XYChart.Series<>();
        seriesDiaY.setName("Diastola");

        if(giorni.toArray().length > 365){
            selezione= 365;
            for(int i = giorni.toArray().length-365; i < giorni.toArray().length; i++){
                seriesSisY.getData().add(new XYChart.Data(giorni.get(i), sistola.get(i)));
                seriesDiaY.getData().add(new XYChart.Data(giorni.get(i), diastola.get(i)));

                sumD = sumD + diastola.get(i);
                sumS = sumS + sistola.get(i);
            }
        }else{
            selezione= giorni.toArray().length;
            for(int i = 0; i < giorni.toArray().length; i++){
                seriesSisY.getData().add(new XYChart.Data(giorni.get(i), sistola.get(i)));
                seriesDiaY.getData().add(new XYChart.Data(giorni.get(i), diastola.get(i)));

                sumD = sumD + diastola.get(i);
                sumS = sumS + sistola.get(i);
            }
        }

        if(selezione != 0){
            media[0]= sumS/selezione;
            media[1]= sumD/selezione;
        }else{
            media[0]= 0;
            media[1]= 0;
        }

        lineChartYear.getData().addAll(seriesSisY,seriesDiaY);
        return media;
    }
    public void Check() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {

      if(Choicegg.getValue().toString().equals("nell'ultima settimana")){
          lineChartWeek.setVisible(true);
          lineChartMonth.setVisible(false);
          lineChartYear.setVisible(false);
          lineChartTodo.setVisible(false);
      }if(Choicegg.getValue().toString().equals("nell'ultimo mese")){
          lineChartMonth.setVisible(true);
            lineChartWeek.setVisible(false);
            lineChartYear.setVisible(false);
            lineChartTodo.setVisible(false);
      }if(Choicegg.getValue().toString().equals("nell'ultimo anno")){
          lineChartYear.setVisible(true);
            lineChartMonth.setVisible(false);
            lineChartWeek.setVisible(false);
            lineChartTodo.setVisible(false);
      }if(Choicegg.getValue().toString().equals("visione sommaria")){
          lineChartTodo.setVisible(true);
            lineChartMonth.setVisible(false);
            lineChartYear.setVisible(false);
            lineChartWeek.setVisible(false);
        }


    }
    private void getMedia(int[] g1, int[] g2, int[] g3, int[] g4) throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {
        int[] risultato = new int[2];

        if(lineChartTodo.isVisible()){
            risultato = g2;
        }if(lineChartMonth.isVisible()){
            risultato = g1;
        }if(lineChartWeek.isVisible()){
            risultato = g4;
        }if(lineChartYear.isVisible()){
            risultato = g3;
        }

        MediaRilevazioni.setText("La media delle pressioni nel grafico risulta essere: \n media sistolica: " +risultato[0]+ "\n media distola: " +risultato[1]);
    }
    private boolean checkDataTerapia(){
        PazienteDao pazienteDao = new PazienteDaoImpl();
        Paziente paziente = null;
        try {
            paziente = pazienteDao.getPazienteFromId(idPazienteSelezionato);
        } catch (SQLException | NullDoseException | NullStringException | NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }

        if(paziente.getTerapia() == null)
            return true;
        else if(LocalDate.now().toString().compareTo(paziente.getTerapia().getDataFine()) < 0)
            return false;
        return true;
    }

}
