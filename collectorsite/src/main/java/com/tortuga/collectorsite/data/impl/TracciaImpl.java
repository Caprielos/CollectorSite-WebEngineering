package com.tortuga.collectorsite.data.impl;


import com.tortuga.collectorsite.data.model.*;
import com.tortuga.framework.data.DataItemImpl;

import java.util.ArrayList;
import java.util.Objects;

public class TracciaImpl extends DataItemImpl<Integer> implements Traccia {

    private String titolo;
    private Double durata;
    private Genere genere;
    private ArrayList<Object> artisti;  //feat

    private ArrayList<Musicista> musicisti;

    public TracciaImpl(){
          titolo = null;
          durata = null;
          genere = null;
          artisti = null ;
          musicisti = null;
    }

    @Override
    public String getTitolo() {
        return this.titolo;
    }

    @Override
    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    @Override
    public Double getDurata() {
        return this.durata;
    }

    @Override
    public String getDurataString(){
        if(this.durata == null || this.durata == 0) return "Nessuna durata specificata";

        String durataString = Double.toString(this.durata);
        durataString = durataString.replace('.', ':');
        return durataString;
    }

    @Override
    public void setDurata(Double durata) {
        this.durata = durata;
    }

    @Override
    public Genere getGenere() {
        return this.genere;
    }

    @Override
    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    @Override
    public ArrayList<Object> getArtisti() {
        return this.artisti;
    }

    @Override
    public void setArtisti(ArrayList<Object> artisti){
        this.artisti = artisti;
    }

    @Override
    public ArrayList<Musicista> getMusicisti() {
        if(this.musicisti == null) this.musicisti = new ArrayList<>();
        return this.musicisti;
    }

    @Override
    public void setMusicisti(ArrayList<Musicista> musicisti){
        this.musicisti = musicisti;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TracciaImpl traccia = (TracciaImpl) o;
        return titolo.equals(traccia.titolo) && durata.equals(traccia.durata) && genere == traccia.genere;
    }

    @Override
    public int hashCode() {
        return Objects.hash(titolo, durata, genere);
    }

    @Override
    public String toString() {
        return "TracciaImpl{" +
                "titolo='" + titolo + '\'' +
                ", durata=" + durata +
                ", genere=" + genere +
                '}';
    }
}
