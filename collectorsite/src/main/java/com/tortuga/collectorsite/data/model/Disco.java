package com.tortuga.collectorsite.data.model;


import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataItem;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public interface Disco extends DataItem<Integer> {

    String getLibretto();
    void setLibretto(String libretto);

    String getTitolo();

    void setTitolo(String titolo);

    double getDurata();
    String getDurataString();

    void setDurata(Double durata);

    Genere getGenere();

    void setGenere(Genere genere);

    String getCopertina();

    void setCopertina(String copertina);

    String getAnno();

    void setAnno(String anno);

    String getBarcode();

    void setBarcode(String barcode);

    String getRetro();

    void setRetro(String retro);

    public ArrayList<Traccia> getTraccia() throws DataException, SQLException;

    public void setTraccia(ArrayList<Traccia> traccia);

    public CasaDiscografica getCasaDiscografica();


    public void setCasaDiscografica(CasaDiscografica casaDiscografica);

    public Object getArtist();

    public void setArtist(Object o);
}
