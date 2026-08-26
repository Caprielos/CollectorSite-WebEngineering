package com.tortuga.collectorsite.data.impl;

import com.tortuga.collectorsite.data.model.*;
import com.tortuga.framework.data.DataItemImpl;

import java.util.Objects;

public class MusicistaImpl extends DataItemImpl<Integer> implements Musicista {

    private String nome;
    private String cognome;
    private Genere genere;
    private String nomearte;

    private Ruolo ruolo;


    public MusicistaImpl() {
        this.genere = null;
        this.nomearte = null;
        this.ruolo = null;
    }

    @Override
    public String getNome() {
        return this.nome;
    }

    @Override
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String getCognome() {
        return this.cognome;
    }

    @Override
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public Genere getGenere() {
        return genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    public String getNomearte() {
        return nomearte;
    }

    public void setNomearte(String nomearte) {
        this.nomearte = nomearte;
    }

    @Override
    public void setRuolo(Ruolo r) {
        this.ruolo = r;
    }

    @Override
    public Ruolo getRuolo() {
        return this.ruolo;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MusicistaImpl musicista = (MusicistaImpl) o;
        return genere == musicista.genere && nomearte.equals(musicista.nomearte);
    }

    @Override
    public int hashCode() {
        return Objects.hash(genere, nomearte);
    }

    @Override
    public String toString() {
        return "MusicistaImpl{" +
                "genere=" + genere.toString() +
                ", nomearte='" + nomearte + '\'' +
                '}';
    }


}
