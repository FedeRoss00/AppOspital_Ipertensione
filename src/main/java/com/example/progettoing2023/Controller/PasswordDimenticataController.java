package com.example.progettoing2023.Controller;

import com.example.progettoing2023.HelloApplication;

import com.example.progettoing2023.Model.DaoImpl.UserDaoImpl;
import com.example.progettoing2023.Model.User;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;


public class PasswordDimenticataController {

    public TextField EmailRecapito;

    public void CheckEmail (KeyEvent EmailEvent){

        if(ContainsDigit(EmailRecapito.getText())){
            EmailRecapito.setStyle("-fx-background-color: #6af3ff");
        }

        else{
            EmailEvent.consume();
            EmailRecapito.setStyle("-fx-background-color: red");
        }
    }

    public static boolean ContainsDigit(String input){
        return input.contains("@");
    }
}
