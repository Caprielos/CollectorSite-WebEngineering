package com.tortuga.collectorsite.data.model;


import com.tortuga.framework.data.DataItem;

import java.util.ArrayList;

public interface Musicista extends Persona {


    String getNomearte();
    void setNomearte(String nomearte);

    Genere getGenere();
    void setGenere(Genere genere);

    void setRuolo(Ruolo r);
    Ruolo getRuolo();



}
