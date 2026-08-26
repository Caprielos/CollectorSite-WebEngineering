package com.tortuga.collectorsite.data.proxy;

import com.tortuga.collectorsite.data.dao.DiscoDAO;
import com.tortuga.collectorsite.data.dao.PersonaDAO;
import com.tortuga.collectorsite.data.impl.CollezioneImpl;
import com.tortuga.collectorsite.data.impl.Utente_Disco;
import com.tortuga.collectorsite.data.model.CType;
import com.tortuga.collectorsite.data.model.Disco;
import com.tortuga.collectorsite.data.model.Persona;
import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataItemProxy;
import com.tortuga.framework.data.DataLayer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CollezioneProxy extends CollezioneImpl implements DataItemProxy {

    protected boolean modified;

    protected DataLayer dataLayer;

    protected int coll_key, user_key;

    public CollezioneProxy(DataLayer dl)
    {
        super();
        this.modified = false;
        this.dataLayer = dl;
        this.coll_key = 0;
        this.user_key = 0;
    }

    //TODO: tutti i metodi del caso

    @Override
    public void setKey(Integer key){
        super.setKey(key);
        this.modified = true;
    }

    @Override
    public String getNome() {
        return super.getNome();
    }

    @Override
    public void setNome(String nome) {
        super.setNome(nome);
        this.modified = true;
    }

    @Override
    public CType getC_type() {
       return super.getC_type();
    }

    @Override
    public void setC_type(CType c_type) {
        super.setC_type(c_type);
        this.modified = true;
    }

    @Override
    public String getDate() {
        return super.getDate();
    }

    @Override
    public void setDate(String date) {
        super.setDate(date);
        this.modified = true;
    }

    @Override
    public Utente getUtente() {
        if(super.getUtente() == null && user_key > 0){
            try{
                super.setUtente( ((PersonaDAO)dataLayer.getDAO(Persona.class)).getUtenteById(user_key));
            }catch (DataException e){
                Logger.getLogger(Utente_DiscoProxy.class.getName()).log(Level.SEVERE, "no disco", e);
            }
        }
        return super.getUtente();
    }

    @Override
    public void setUtente(Utente utenteImpl) {
        super.setUtente(utenteImpl);
        this.modified = true;
    }

    @Override
    public ArrayList<Utente_Disco> getDisco() {
        if(super.getDisco() == null && coll_key > 0){
            try{
                super.setDisco((ArrayList<Utente_Disco>) ((DiscoDAO)dataLayer.getDAO(Disco.class)).getUtenteDischiByColl(coll_key));
            }catch (DataException e){
                Logger.getLogger(Utente_DiscoProxy.class.getName()).log(Level.SEVERE, "no disco", e);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return super.getDisco();
    }

    public void setCollKey(int collk){
        this.coll_key = collk;
        super.setDisco(null);
    }

    public void setUserKey(int uk){
        this.coll_key = uk;
        super.setUtente(null);
    }

    @Override
    public void setDisco(ArrayList<Utente_Disco> discoImpl) {
        super.setDisco(discoImpl);
        this.modified = true;
    }


    @Override
    public boolean isModified() {
        return this.modified;
    }

    @Override
    public void setModified(boolean dirty) {
        this.modified = dirty;
    }
}
