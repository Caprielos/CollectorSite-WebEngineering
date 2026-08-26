package com.tortuga.collectorsite.data.model;

import com.tortuga.framework.data.DataItem;

public interface Persona extends DataItem<Integer> {


    String getNome();

    void setNome(String nome);

    String getCognome();
    void setCognome(String cognome);
}
