package com.tortuga.collectorsite.data.impl;


import com.tortuga.collectorsite.data.model.Disco;
import com.tortuga.collectorsite.data.model.Stato;
import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.data.DataItemImpl;

public class Utente_Disco extends DataItemImpl<Integer> {

    private String commento;
    private Double valore;
    private Stato stato;

    private int quantita;

    private Utente utente;

    private Disco disco;

    public Utente getUtente() {
        return utente;
    }

    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    public Disco getDisco() {
        return disco;
    }

    public void setDisco(Disco disco) {
        this.disco = disco;
    }

    public String getCommento() {
        return this.commento;
    }

    public void setCommento(String commento) {
        this.commento = commento;
    }

    public Double getValore() {
        return this.valore;
    }

    public void setValore(Double valore) {
        this.valore = valore;
    }

    public Stato getStato() {
        return this.stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }


    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }
}
