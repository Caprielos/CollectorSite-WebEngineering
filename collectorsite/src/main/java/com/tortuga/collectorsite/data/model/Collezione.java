package com.tortuga.collectorsite.data.model;


import com.tortuga.collectorsite.data.impl.Utente_Disco;
import com.tortuga.framework.data.DataItem;

import java.util.ArrayList;

public interface Collezione extends DataItem<Integer> {

    String getNome();
    void setNome(String nome);

    CType getC_type();

    void setC_type(CType c_type);

    String getDate();
    void setDate(String date);


    Utente getUtente();

    void setUtente(Utente utente);

    ArrayList<Utente_Disco> getDisco();

    void setDisco(ArrayList<Utente_Disco> disco);

    ArrayList<Utente> getUtenteCondiviso();

    void setUtenteCondiviso(ArrayList<Utente> utenteCondiviso);
    void addUtenteCondiviso(Utente utente);

    boolean isShared();


}
