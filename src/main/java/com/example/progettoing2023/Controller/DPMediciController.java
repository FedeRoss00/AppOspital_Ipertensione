package com.example.progettoing2023.Controller;

import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class DPMediciController implements Initializable{

    public Label ID;
    public Label Email;
    public Label Password;
    public TextArea TextNU;
    public TextArea TextEmail;
    public TextArea TextPassword;
    public Button MNU;
    public Button MEmail;
    public Button MPassword;
    public Button Salva;
    public String user= LoginController.getInstance().username();

    public void initialize(URL location, ResourceBundle resources) {
        ID.setText(user);


    }





}
