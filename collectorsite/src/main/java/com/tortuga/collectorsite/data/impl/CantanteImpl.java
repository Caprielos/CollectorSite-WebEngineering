package com.tortuga.collectorsite.data.impl;


import com.tortuga.collectorsite.data.model.*;
import com.tortuga.framework.data.DataItemImpl;
import java.util.Objects;

public class CantanteImpl extends DataItemImpl<Integer> implements Cantante {

    private String nome;
    private String cognome;
    private Genere genere;
    private String nomearte;


    public CantanteImpl() {
        this.genere = null;
        this.nomearte = null;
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CantanteImpl cantante = (CantanteImpl) o;
        return genere == cantante.genere && nomearte.equals(cantante.nomearte);
    }

    @Override
    public int hashCode() {
        return Objects.hash(genere, nomearte);
    }

    @Override
    public String toString() {
        return "CantanteImpl{" +
                "genere=" + genere.name() +
                ", nomearte='" + nomearte + '\'' +
                '}';
    }
}
