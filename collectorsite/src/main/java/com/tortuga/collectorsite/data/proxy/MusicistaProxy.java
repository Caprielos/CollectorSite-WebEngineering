package com.tortuga.collectorsite.data.proxy;

import com.tortuga.collectorsite.data.impl.MusicistaImpl;
import com.tortuga.collectorsite.data.model.Band;
import com.tortuga.collectorsite.data.model.Genere;
import com.tortuga.collectorsite.data.model.Ruolo;
import com.tortuga.framework.data.DataItemProxy;
import com.tortuga.framework.data.DataLayer;

import java.util.ArrayList;

public class MusicistaProxy extends MusicistaImpl implements DataItemProxy {

    protected boolean modified;
    protected DataLayer dataLayer;

    public MusicistaProxy(DataLayer d){
        this.dataLayer = d;
        this.modified = false;
    }

    @Override
    public void setKey(Integer key){
        super.setKey(key);
        this.modified = true;
    }

    @Override
    public void setNome(String nome) {
        super.setNome(nome);
        this.modified = true;
    }

    @Override
    public void setCognome(String cognome) {
        super.setCognome(cognome);
        this.modified = true;
    }

    @Override
    public void setGenere(Genere genere) {
        super.setGenere(genere);
        this.modified = true;
    }
    @Override
    public void setNomearte(String nomearte) {
        super.setNomearte(nomearte);
        this.modified = true;
    }

    @Override
    public void setRuolo(Ruolo r) {
       super.setRuolo(r);
        this.modified = true;
    }

    @Override
    public boolean isModified() {
        return modified;
    }

    @Override
    public void setModified(boolean dirty) {
        this.modified = dirty;
    }
}
