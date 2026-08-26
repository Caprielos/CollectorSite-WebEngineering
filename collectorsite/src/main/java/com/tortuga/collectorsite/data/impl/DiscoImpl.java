package com.tortuga.collectorsite.data.impl;


import com.tortuga.collectorsite.data.model.*;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataItemImpl;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class DiscoImpl extends DataItemImpl<Integer> implements Disco {


    private ArrayList<Traccia> traccia;
    private String titolo;
    private Double durata;
    private Genere genere;
    private String copertina;
    private String anno;
    private String barcode;
    private String libretto;
    private String retro;
    private CasaDiscografica casaDiscografica;

    private Object artist;

    public DiscoImpl(){
        super();
        traccia = null;
        titolo = null;
        durata = null;
        genere = null;
        copertina = null;
        anno = null;
        barcode = null;
        libretto = null;
        retro = null;
        artist = null;
        casaDiscografica = null;
    }

    public String getLibretto() {
        return this.libretto;
    }


    public void setLibretto(String libretto) {
        this.libretto = libretto;
    }

    public String getTitolo() {
        return this.titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public double getDurata() {
        return this.durata;
    }

    @Override
    public String getDurataString(){
        if(this.durata == null || this.durata == 0) return "Nessuna durata specificata";

        String durataString = Double.toString(this.durata);
        durataString = durataString.replace('.', ':');
        return durataString;
    }

    public void setDurata(Double durata) {
        this.durata = durata;
    }

    public Genere getGenere() {
        return this.genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    public String getCopertina() {
        return this.copertina;
    }

    public void setCopertina(String copertina) {
        this.copertina = copertina;
    }

    public String getAnno() {
        return this.anno;
    }

    public void setAnno(String anno) {
        this.anno = anno;
    }

    public String getBarcode() {
        return this.barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public String getRetro() {
        return this.retro;
    }

    public void setRetro(String retro) {
        this.retro = retro;
    }

    public ArrayList<Traccia> getTraccia() throws DataException, SQLException {
        return this.traccia;
    }

    @Override
    public void setTraccia(ArrayList<Traccia> traccia) {
    }

    public CasaDiscografica getCasaDiscografica() {
        return casaDiscografica;
    }


    public void setCasaDiscografica(CasaDiscografica casaDiscografica) {
        this.casaDiscografica = casaDiscografica;
    }

    @Override
    public Object getArtist() {
        return this.artist;
    }

    @Override
    public void setArtist(Object o) {
        this.artist = o;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DiscoImpl disco = (DiscoImpl) o;
        return  traccia.equals(disco.traccia) && titolo.equals(disco.titolo) &&
                durata.equals(disco.durata) && genere == disco.genere && copertina.equals(disco.copertina) &&
                anno.equals(disco.anno) && barcode.equals(disco.barcode) && libretto.equals(disco.libretto) &&
                retro.equals(disco.retro) ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(traccia, titolo, durata, genere, copertina, anno, barcode, libretto,
                retro, casaDiscografica);
    }

    @Override
    public String toString() {
        return "DiscoImpl{" +
                "traccia=" + traccia +
                ", titolo='" + titolo + '\'' +
                ", durata=" + durata +
                ", genere=" + genere +
                ", copertina='" + copertina + '\'' +
                ", anno=" + anno +
                ", barcode='" + barcode + '\'' +
                ", libretto='" + libretto + '\'' +
                ", retro='" + retro + '\'' +
                ", casaDiscografica=" + casaDiscografica +
                '}';
    }


    public String toJson(){
        return "{" +
                "\"titolo\":\"" + titolo + '\"' +
                ", \"durata\":\"" + durata + '\"' +
                ", \"genere\":\"" + genere + '\"' +
                ", \"copertina\":\"" + copertina + '\"' +
                ", \"anno\":\"" + anno + '\"' +
                ", \"barcode\":\"" + barcode + '\"' +
                ", \"libretto\":\"" + libretto +  '\"' +
                ", \"retro\":\"" + retro + '\"' +
                ", \"band\":" + ((Band)artist).toJson()  +
                ", \"casaDiscografica\":" + casaDiscografica.toJson() +
                '}';
    }
}
