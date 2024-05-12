package com.example.progettoing2023.Model;

import java.lang.String;
import java.util.Optional;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

public class Paziente {
    private final SimpleStringProperty idPaziente;
    private final SimpleStringProperty nome;
    private final SimpleStringProperty cognome;
    private final SimpleStringProperty email;
    private final SimpleObjectProperty<Terapia> terapia;
    private final SimpleStringProperty medicoDiRiferimento;

    //dati aggiuntivi del paziente inseriti dal medico
    private final SimpleStringProperty fattoriRischio;
    private final SimpleStringProperty patologiePregresse;
    private final SimpleStringProperty ulterioriPatologie;

    public Paziente(String nome, String cognome, String email, Terapia terapia, String medicoDiRiferimento,
                    String fattoriRischio, String patologiePregresse, String ulterioriPatologie) {

        this.idPaziente = new SimpleStringProperty(nome.substring(0,3) + cognome.substring(0,3) + email.substring(0,3));
        this.nome = new SimpleStringProperty(nome);
        this.cognome = new SimpleStringProperty(cognome);
        this.email = new SimpleStringProperty(email);
        this.terapia = new SimpleObjectProperty<>(terapia);
        this.fattoriRischio = new SimpleStringProperty(fattoriRischio);
        this.patologiePregresse = new SimpleStringProperty(patologiePregresse);
        this.ulterioriPatologie = new SimpleStringProperty(ulterioriPatologie);
        this.medicoDiRiferimento = new SimpleStringProperty(medicoDiRiferimento);
    }
    public Paziente(String nome, String cognome, String email, String medicoDiRiferimento,
                    String fattoriRischio, String patologiePregresse, String ulterioriPatologie) {

        this.idPaziente = new SimpleStringProperty(nome.substring(0,3) + cognome.substring(0,3) + email.substring(0,3));
        this.nome = new SimpleStringProperty(nome);
        this.cognome = new SimpleStringProperty(cognome);
        this.email = new SimpleStringProperty(email);
        this.terapia = new SimpleObjectProperty<>(null);
        this.fattoriRischio = new SimpleStringProperty(fattoriRischio);
        this.patologiePregresse = new SimpleStringProperty(patologiePregresse);
        this.ulterioriPatologie = new SimpleStringProperty(ulterioriPatologie);
        this.medicoDiRiferimento = new SimpleStringProperty(medicoDiRiferimento);

    }


    public String getId (){
        return idPaziente.get();
    }
    public String getNome() {return nome.get();}
    public String getCognome(){ return cognome.get();}
    public String getEmail(){return email.get();}
    public String getMedicoRif(){ return medicoDiRiferimento.get();}
    public Terapia getTerapia(){return terapia.get();}
    public String toString(){
        return getId();
    }
}
