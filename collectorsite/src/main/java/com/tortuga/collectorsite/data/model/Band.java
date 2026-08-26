package com.tortuga.collectorsite.data.model;


import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataItem;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface Band extends DataItem<Integer> {

    String getNomearte();
    void setNomearte(String nome_arte);
    Genere getGenere();
    void setGenere(Genere genere);
    Cantante getCantante() throws DataException;
    void setCantante(Cantante cantante);
    List<Musicista> getMusicista() throws SQLException, DataException;
    void setMusicista(ArrayList<Musicista> musicista);

    String toJson();
}
