package com.example.progettoing2023.Controller;

import com.example.progettoing2023.HelloApplication;

import com.example.progettoing2023.Model.Dao.PazienteDao;
import com.example.progettoing2023.Model.Dao.RilevazioneDao;
import com.example.progettoing2023.Model.DaoImpl.PazienteDaoImpl;
import com.example.progettoing2023.Model.DaoImpl.RilevazioneDaoImpl;
import com.example.progettoing2023.Model.DaoImpl.UserDaoImpl;
import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import com.example.progettoing2023.Model.Paziente;
import com.example.progettoing2023.Model.Rilevazione;
import com.example.progettoing2023.Model.User;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class LoginController implements Initializable {
    public UserDaoImpl userDao;
    public PazienteDao pazienteDao;
    public String loginInstance;
    public TextField emailField, passwordField;
    public Label messageLabel;
    public ImageView eyeImage;
    public Label showPassword;
    public Hyperlink passwordDimenticata;


    private static LoginController instance;
    public static LoginController getInstance(){
        return instance;
    }
    public LoginController(){
        instance = this;
    }
    public String username(){
        return emailField.getText();
    }

    public void initialize(URL location, ResourceBundle resources) {

        showPassword.setVisible(false);

        eyeImage.setOnMouseClicked(event -> {
            showPassword.textProperty().bind(Bindings.concat(passwordField.getText()));
            if(showPassword.isVisible()){
                showPassword.setVisible(false);
            } else{
                showPassword.setVisible(true);
            }
        });
        passwordDimenticata.setOnMouseClicked(event ->{
            try{
                FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("Login/PasswordDimenticata.fxml"));
                Parent root = loader.load();

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.show();
            }

            catch(IOException e) {
                e.printStackTrace();
            }
        });
    }

    public void login() throws IOException {
        try{
            if(checkLogin(emailField.getText(), passwordField.getText())){
                if(userDao.getUser(emailField.getText()).getType()){
                    //caricamento homepage Pazienti
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pazienti/PazientiView.fxml"));
                    Scene pazientiScene = new Scene(fxmlLoader.load(), 450, 800);
                    Stage stage = (Stage) emailField.getScene().getWindow();
                    stage.setFullScreen(true);
                    stage.setScene(pazientiScene);
                }else{
                    //caricamento homepage Medici
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Medici/MediciView.fxml"));
                    Scene mediciScene = new Scene(fxmlLoader.load(), 450, 800);
                    Stage stage = (Stage) emailField.getScene().getWindow();
                    stage.setScene(mediciScene);

                    checkAndamentoTerapie();
                }
            }else {
                Alert loginFailedAlert = new Alert(Alert.AlertType.WARNING);

                loginFailedAlert.setTitle("Login fallito");
                loginFailedAlert.setHeaderText("Login fallito");
                loginFailedAlert.setContentText("Username o password errati.\n");

                loginFailedAlert.showAndWait();
            }
        }catch (SQLException sqle){
            System.out.println("Error: " + sqle.getMessage());
        } catch (NullDoseException e) {
            throw new RuntimeException(e);
        } catch (NullStringException e) {
            throw new RuntimeException(e);
        } catch (NullDailyFrequenceException e) {
            throw new RuntimeException(e);
        }
    }

    public void checkAndamentoTerapie() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {
        pazienteDao = new PazienteDaoImpl();

        List<String> listaPazienti = pazienteDao.getAllPazientiId();

        List<String> pazientiToCheck = new ArrayList<>();

        for(String paziente: listaPazienti){
            if(!check3day(paziente)){
                pazientiToCheck.add(paziente);
            }
        }

        if(pazientiToCheck.toArray().length > 0){
            Alert alert = new Alert(Alert.AlertType.WARNING);

            alert.setTitle("Attenzione");
            alert.setHeaderText("");
            alert.setContentText("Uno o più pazienti non stanno seguendo correttamente la terapia!");

            alert.showAndWait();
        }
    }
    public boolean check3day(String idPaziente) throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException {
        //metodo che restituisce true la terapia è seguita correttamente
        //                         false la terapia non è seguita correttamente

        pazienteDao = new PazienteDaoImpl();
        Paziente paziente = pazienteDao.getPazienteFromId(idPaziente);

        //se al paziente non è stata assegnata una terapia non c'è alcun controllo da fare
        if(paziente.getTerapia() == null)
            return true;

        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        //devo verificare che siano passati almeno 3 giorni dall'inizio della terapia
        if(((today.getYear() < Integer.parseInt(paziente.getTerapia().getDataInizio().substring(0,4))) || (today.getMonthValue() < Integer.parseInt(paziente.getTerapia().getDataInizio().substring(5,7))) ||
                (today.getDayOfMonth() - Integer.parseInt(paziente.getTerapia().getDataInizio().substring(8, 10)) < 3)))
            return true;

        RilevazioneDao rilevazioneDao = new RilevazioneDaoImpl();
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
    public void checkAndamentoPressioni() throws NullDoseException, NullStringException, SQLException, NullDailyFrequenceException {

        pazienteDao = new PazienteDaoImpl();

        List<String> listaPazienti = pazienteDao.getAllPazientiId();
        List<String> pazientiToCheck = new ArrayList<>();

        for(String paziente: listaPazienti){
            if(check3press(paziente) == 1){
                pazientiToCheck.add(paziente);
            }else if(check3press(paziente)== 2){
                Alert alert = new Alert(Alert.AlertType.WARNING);

                alert.setTitle("ATTENZIONE");
                alert.setHeaderText("");
                alert.setContentText("AVVERTIRE PRONTO SOCCORSO! (118)");

                alert.showAndWait();
                pazientiToCheck.add(paziente);
            }
        }

        if(pazientiToCheck.toArray().length > 0){
            Alert alert = new Alert(Alert.AlertType.WARNING);

            alert.setTitle("Attenzione");
            alert.setHeaderText("");
            alert.setContentText("Uno o più pazienti hanno pressioni oltre le soglie!");

            alert.showAndWait();
        }

    }
    public int check3press(String id) throws SQLException, NullDoseException, NullStringException, NullDailyFrequenceException{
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
    private boolean checkLogin(String email, String password) throws SQLException {
        userDao = new UserDaoImpl();

        User user = userDao.getUser(email);

        if(user.getEmail() != null) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                loginInstance = email;
                return true;
            }
        }
        return false;
    }


}