package com.tortuga.collectorsite.data.proxy;

import com.tortuga.collectorsite.data.dao.PersonaDAO;
import com.tortuga.collectorsite.data.impl.BandImpl;
import com.tortuga.collectorsite.data.model.Cantante;
import com.tortuga.collectorsite.data.model.Genere;
import com.tortuga.collectorsite.data.model.Musicista;
import com.tortuga.collectorsite.data.model.Persona;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataItemProxy;
import com.tortuga.framework.data.DataLayer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BandProxy extends BandImpl implements DataItemProxy {

    protected boolean modified;
    protected DataLayer dataLayer;
    protected int cantante_id = 0;

    public BandProxy (DataLayer d){
        super();
        this.dataLayer = d;
        this.modified = false;
        cantante_id = 0;

    }

    @Override
    public void setNomearte(String nome_arte) {
        super.setNomearte(nome_arte);
        this.modified = true;
    }

    @Override
    public void setGenere(Genere genere) {
        super.setGenere(genere);
        this.modified = true;
    }

    @Override
    public void setCantante(Cantante cantanteImpl) {
        super.setCantante(cantanteImpl);
        if(cantanteImpl != null){
            this.cantante_id = cantanteImpl.getKey();
        }else{
            this.cantante_id = 0;
        }
        this.modified = true;

    }

    @Override
    public Cantante getCantante() throws DataException{
        if(super.getCantante() == null && cantante_id > 0){
            try{
                super.setCantante(((PersonaDAO) dataLayer.getDAO(Cantante.class)).getCantante(cantante_id));
            }catch (DataException e){
                Logger.getLogger(BandProxy.class.getName()).log(Level.SEVERE, "Errore in getCantante di BandProxy", e);
            }
        }
        return super.getCantante();
    }
    @Override
    public void setMusicista(ArrayList<Musicista> musicistaImpl) {
       super.setMusicista(musicistaImpl);
        this.modified = true;

    }

    @Override
    public List<Musicista> getMusicista() throws SQLException, DataException {
        if(super.getMusicista() == null){
            super.setMusicista((ArrayList<Musicista>) ((PersonaDAO) dataLayer.getDAO(Persona.class)).getMusicisti(this.getKey()));
        }
        return super.getMusicista();
    }

    @Override
    public void setKey(Integer key){
        super.setKey(key);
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

    public void setCantanteKey(int cantante_id) {
        this.cantante_id = cantante_id;
        //resettiamo la cache dell'cantante
        //reset cantante cache
        super.setCantante(null);
    }
}
