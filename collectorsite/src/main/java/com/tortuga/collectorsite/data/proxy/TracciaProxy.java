package com.tortuga.collectorsite.data.proxy;

import com.tortuga.collectorsite.data.dao.ArtistaHelperDAO;
import com.tortuga.collectorsite.data.dao.DiscoDAO;
import com.tortuga.collectorsite.data.dao.PersonaDAO;
import com.tortuga.collectorsite.data.dao.TracciaDAO;
import com.tortuga.collectorsite.data.impl.BandImpl;
import com.tortuga.collectorsite.data.impl.CantanteImpl;
import com.tortuga.collectorsite.data.impl.Utente_Disco;
import com.tortuga.collectorsite.data.model.*;
import com.tortuga.collectorsite.data.impl.TracciaImpl;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataItemProxy;
import com.tortuga.framework.data.DataLayer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TracciaProxy extends TracciaImpl implements DataItemProxy {
    protected boolean modified;
    protected DataLayer datalayer;

    protected int track_id;

    public TracciaProxy(DataLayer d){
        super();
        this.datalayer = d;
        this.modified = false;
        this.track_id = 0;
    }

    @Override
    public void setTitolo(String titolo){
        super.setTitolo(titolo);
        this.modified = true;
    }

    @Override
    public void setDurata(Double durata){
        super.setDurata(durata);
        this.modified = true;
    }

    @Override
    public void setGenere(Genere genere){
        super.setGenere(genere);
        this.modified = true;
    }

    @Override
    public ArrayList<Musicista> getMusicisti() {
        if((super.getMusicisti() == null || super.getMusicisti().isEmpty()) && track_id > 0){

            try{
                super.setMusicisti((ArrayList<Musicista>) ((PersonaDAO) datalayer.getDAO(Persona.class)).getMusicistiByTrack(this.getKey()));
            }catch (DataException | SQLException e){
                Logger.getLogger(Utente_DiscoProxy.class.getName()).log(Level.SEVERE, "no jfbsjdf", e);
            }
        }
        return super.getMusicisti();
    }

    @Override
    public void setMusicisti(ArrayList<Musicista> musicisti) {
        super.setMusicisti(musicisti);
    }


    @Override
    public ArrayList<Object> getArtisti() {
        if(super.getArtisti() == null){
            try{
                super.setArtisti((ArrayList<Object>)((ArtistaHelperDAO)datalayer.getDAO(Object.class)).getArtisti(this.getKey()));
            }catch (DataException e){
                Logger.getLogger(TracciaProxy.class.getName()).log(Level.SEVERE, "no jfbsjdf", e);
            }
        }
        return super.getArtisti();
    }

    @Override
    public void setArtisti(ArrayList<Object> artisti){
        super.setArtisti(artisti);
        this.modified = true;
    }



    public void setTrackKey(int tk)
    {
        this.track_id = tk;
        super.setMusicisti(null);
    }

    @Override
    public void setModified(boolean dirty) {
        this.modified = dirty;
    }

    @Override
    public boolean isModified() {
        return modified;
    }
}
