package com.example.progettoing2023.Model;

import com.example.progettoing2023.Model.Exceptions.NullDailyFrequenceException;
import com.example.progettoing2023.Model.Exceptions.NullDoseException;
import com.example.progettoing2023.Model.Exceptions.NullStringException;
import javafx.beans.property.SimpleStringProperty;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Terapia {
    private final SimpleStringProperty nomeFarmaci;
    private final SimpleStringProperty dataInizio;
    private final SimpleStringProperty dataFine;
    private final SimpleStringProperty quantita;
    private final SimpleStringProperty indicazioni;
    private final boolean type;

    public Terapia(String nomeFarmaci, String dataInizio, String dataFine, String quantita, String indicazioni, boolean type) throws NullStringException, NullDoseException {

        int numFarmaci = (int) Arrays.stream(nomeFarmaci.split(", ")).count();
        int numQuantita = (int) Arrays.stream(quantita.split(", ")).count();

        List<Integer> q = new ArrayList<>();
        Arrays.stream(quantita.split(", ")).forEach(s -> {
            q.add(Integer.valueOf(s));
        });
        int sumQ = q.stream().mapToInt(i -> i).sum();

        if(nomeFarmaci.isEmpty()){
            throw new NullStringException();
        } if(numFarmaci != numQuantita || sumQ == 0){
            throw new NullDoseException();
        }


        this.nomeFarmaci = new SimpleStringProperty(nomeFarmaci);
        this.dataInizio = new SimpleStringProperty(dataInizio);
        this.dataFine = new SimpleStringProperty(dataFine);
        this.quantita = new SimpleStringProperty(quantita);
        this.indicazioni = new SimpleStringProperty(indicazioni);
        this.type = type;
    }

    public SimpleStringProperty getFarmaciProperty(){return nomeFarmaci;}
    public SimpleStringProperty getDataInizioProperty(){return dataInizio;}
    public SimpleStringProperty getDataFineProperty(){return dataFine;}
    public SimpleStringProperty getQuantitaProperty(){return quantita;}
    public SimpleStringProperty getIndicazioniProperty(){return indicazioni;}

    public String getNomeFarmaci() {return nomeFarmaci.get();}
    public String getDataInizio() {return dataInizio.get();}
    public String getDataFine() {
        return dataFine.get();
    }
    public String getQuantita() {return quantita.get();}
    public String getIndicazioni() {
        return indicazioni.get();
    }


}
