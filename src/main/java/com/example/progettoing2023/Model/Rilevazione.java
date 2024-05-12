package com.example.progettoing2023.Model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

public class Rilevazione {

    //dati che costituiscono le rilevazioni giornaliere
    private final SimpleStringProperty idRilevazione;
    private final SimpleIntegerProperty pressioneDiastolica;
    private final SimpleIntegerProperty pressioneSistolica; //dopo le due pressioni devono essere visualizzate es 80/120
    private final SimpleStringProperty giorno;
    private final SimpleStringProperty sintomi;
    private final SimpleObjectProperty<Paziente> paziente;
    private final SimpleStringProperty farmaciAssunti;
    private final SimpleStringProperty quantita;
    private final SimpleStringProperty indicazioni;



    public Rilevazione(Integer pressioneDiastolica, Integer pressioneSistolica,
                       String giorno, String sintomi, Paziente paziente, String farmaciAssunti, String quantita, String indicazioni){

        this.idRilevazione = new SimpleStringProperty(paziente.getId() + giorno);
        this.paziente = new SimpleObjectProperty<>(paziente);
        this.pressioneDiastolica = new SimpleIntegerProperty(pressioneDiastolica);
        this.pressioneSistolica = new SimpleIntegerProperty(pressioneSistolica);
        this.giorno = new SimpleStringProperty(giorno);
        this.sintomi = new SimpleStringProperty(sintomi);
        this.farmaciAssunti = new SimpleStringProperty(farmaciAssunti);
        this.quantita = new SimpleStringProperty(quantita);
        this.indicazioni = new SimpleStringProperty(indicazioni);

    }


    public SimpleStringProperty getId() {
        return idRilevazione;
    }
    public Paziente getPaziente(){
        return paziente.get();
    }
    public SimpleIntegerProperty getDiast(){
        return pressioneDiastolica;
    }
    public SimpleIntegerProperty getSist(){
        return pressioneSistolica;
    }
    public SimpleStringProperty getGiorno(){
        return giorno;
    }
    public String getSintomi(){
        return sintomi.get();
    }
    public SimpleStringProperty getFarmaci(){ return farmaciAssunti;}
    public String getQuantita(){return quantita.get();}
    public String getIndicazioni(){return indicazioni.get();}
}
