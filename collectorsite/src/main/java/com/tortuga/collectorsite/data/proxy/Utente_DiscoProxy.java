package com.tortuga.collectorsite.data.proxy;

import com.tortuga.collectorsite.data.dao.DiscoDAO;
import com.tortuga.collectorsite.data.dao.PersonaDAO;
import com.tortuga.collectorsite.data.impl.Utente_Disco;
import com.tortuga.collectorsite.data.model.Disco;
import com.tortuga.collectorsite.data.model.Persona;
import com.tortuga.collectorsite.data.model.Stato;
import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataItemProxy;
import com.tortuga.framework.data.DataLayer;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Utente_DiscoProxy extends Utente_Disco implements DataItemProxy {

    protected boolean modified;
    protected DataLayer dataLayer;
    protected int disco_key;
    protected int utente_key;

    public Utente_DiscoProxy(DataLayer d){
        this.dataLayer = d;
        this.modified = false;
    }

    @Override
    public Utente getUtente() {
        if(super.getUtente() == null && utente_key > 0){
            try{
                super.setUtente(((PersonaDAO) dataLayer.getDAO(Persona.class)).getUtenteById(utente_key));
            }catch (DataException e){
                Logger.getLogger(Utente_DiscoProxy.class.getName()).log(Level.SEVERE, "no utente", e);
            }
        }
        return super.getUtente();
    }

    @Override
    public void setUtente(Utente utente) {
        super.setUtente(utente);
        this.modified = true;
    }

    @Override
    public Disco getDisco() {
        if(super.getDisco() == null && disco_key > 0){
            try{
                super.setDisco(((DiscoDAO)dataLayer.getDAO(Disco.class)).getDisco(disco_key));
            }catch (DataException e){
                Logger.getLogger(Utente_DiscoProxy.class.getName()).log(Level.SEVERE, "no disco", e);
            }
        }
        return super.getDisco();
    }

    @Override
    public void setDisco(Disco disco) {
        super.setDisco(disco);
    }

    @Override
    public void setCommento(String commento) {
        super.setCommento(commento);
        this.modified = true;
    }

    @Override
    public void setValore(Double valore) {
        super.setValore(valore);
        this.modified = true;
    }

    @Override
    public void setStato(Stato stato) {
        super.setStato(stato);
        this.modified = true;
    }

    @Override
    public void setQuantita(int quantita) {
        super.setQuantita(quantita);
        this.modified = true;
    }

    @Override
    public int getQuantita() {
        return super.getQuantita();
    }

    @Override
    public boolean isModified() {
        return modified;
    }

    @Override
    public void setModified(boolean dirty) {
        this.modified = dirty;
    }

    public void setDiscoKey(int disco_key){
        this.disco_key = disco_key;
        super.setDisco(null);
    }

    public int getDiscoKey(){
        return this.disco_key;
    }

    public void setUtenteKey(int utente_key){
        this.utente_key = utente_key;
        super.setUtente(null);
    }
}
