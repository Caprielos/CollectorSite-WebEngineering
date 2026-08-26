package com.tortuga.collectorsite.data.impl;


import com.tortuga.collectorsite.data.model.*;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataItemImpl;

import java.sql.SQLException;
import java.util.*;

public class BandImpl extends DataItemImpl<Integer> implements Band {

    private String nomearte;
    private Genere genere;
    private ArrayList<Musicista> musicistaImpl;
    private Cantante cantanteImpl;

    public BandImpl() {
        this.nomearte = null;
        this.genere = null;
        this.musicistaImpl = null;
        this.cantanteImpl = null;
    }


    @Override
    public String getNomearte() {
        return this.nomearte;
    }

    @Override
    public void setNomearte(String nome_arte) {
        this.nomearte = nome_arte;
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
    public Cantante getCantante() throws DataException {
        return this.cantanteImpl;
    }

    @Override
    public void setCantante(Cantante cantanteImpl) {
        this.cantanteImpl = cantanteImpl;
    }

    @Override
    public List<Musicista> getMusicista() throws SQLException, DataException {
        return this.musicistaImpl;
    }

    @Override
    public void setMusicista(ArrayList<Musicista> musicistaImpl) {
        this.musicistaImpl = musicistaImpl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BandImpl band = (BandImpl) o;
        return Objects.equals(nomearte, band.nomearte) && genere == band.genere &&
                Objects.equals(musicistaImpl, band.musicistaImpl) &&
                Objects.equals(cantanteImpl, band.cantanteImpl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomearte, genere, musicistaImpl, cantanteImpl);
    }

    @Override
    public String toString() {

        Map<String, Ruolo> bl = new HashMap<>();

        for (Musicista b : musicistaImpl)
            bl.put(b.getNomearte(), b.getRuolo());

        return "{" +
                "nome:'" + nomearte + '\'' +
                ", genere:" + genere.name() +
                ", musicistaImpl:" + bl +
                ", cantanteImpl:" + cantanteImpl +
                '}';
    }

    @Override
    public String toJson() {

        return "{" +
                "\"nome\":\"" + nomearte + '\"' +
                ", \"genere\":\"" + genere.toString() + "\"" +
                '}';
    }
}
