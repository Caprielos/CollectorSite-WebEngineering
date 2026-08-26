package com.tortuga.collectorsite.data.proxy;

import com.tortuga.collectorsite.data.dao.ArtistaHelperDAO;
import com.tortuga.collectorsite.data.dao.CasaDiscograficaDAO;
import com.tortuga.collectorsite.data.dao.DiscoDAO;
import com.tortuga.collectorsite.data.dao.PersonaDAO;
import com.tortuga.collectorsite.data.impl.*;
import com.tortuga.collectorsite.data.model.*;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataItemProxy;
import com.tortuga.framework.data.DataLayer;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;


public class DiscoProxy extends DiscoImpl implements DataItemProxy {

   protected boolean modified;
   protected DataLayer dataLayer;
   protected int artist_key;

   protected int casad_key;

   public DiscoProxy (DataLayer d){
       super();
       this.dataLayer = d;
       this.modified = false;
   }


   @Override
   public void setKey(Integer key){
       super.setKey(key);
       this.modified = true;
   }
    @Override
    public String getLibretto() {
        return null;
    }

    @Override
    public void setLibretto(String libretto) {
        super.setLibretto(libretto);
        this.modified = true;
    }

    @Override
    public void setTitolo(String titolo) {
        super.setTitolo(titolo);
        this.modified = true;
    }

    @Override
    public void setDurata(Double durata) {
        super.setDurata(durata);
        this.modified = true;
    }

    @Override
    public void setGenere(Genere genere) {
        super.setGenere(genere);
        this.modified = true;
    }

    @Override
    public void setCopertina(String copertina) {
        super.setCopertina(copertina);
        this.modified = true;
    }

    @Override
    public void setAnno(String anno) {
        super.setAnno(anno);
        this.modified = true;
    }

    @Override
    public void setBarcode(String barcode) {
        super.setBarcode(barcode);
        this.modified = true;
    }

    @Override
    public void setRetro(String retro) {
        super.setRetro(retro);
        this.modified = true;
    }

    @Override
    public void setTraccia(ArrayList<Traccia> tracce) {
        super.setTraccia(tracce);
        this.modified = true;
    }

    @Override
    public ArrayList<Traccia> getTraccia() throws DataException, SQLException {
       if(super.getTraccia() == null){
           System.out.println("Sono dentro if in getTRaccia in TRacciaProxy");
           super.setTraccia((ArrayList<Traccia>) ((DiscoDAO)dataLayer.getDAO(Disco.class)).getTracce(this.getKey()));
           //TODO controlla se funziona, oppure switcha param in disco
       }
       return super.getTraccia();
    }
    @Override
    public void setArtist(Object o){
       super.setArtist(o);
       this.modified = true;
    }

    @Override
    public Object getArtist(){
       if(super.getArtist() == null && artist_key > 0){
           try {
               super.setArtist(((ArtistaHelperDAO)dataLayer.getDAO(Object.class)).getArtista(artist_key));
           }catch (DataException e){
               Logger.getLogger(DiscoProxy.class.getName()).log(Level.SEVERE, "no disco", e);
           }
       }
       return super.getArtist();
    }
    @Override
    public void setCasaDiscografica(CasaDiscografica casaDiscografica) {
        super.setCasaDiscografica(casaDiscografica);
        this.modified = true;
    }

    @Override
    public CasaDiscografica getCasaDiscografica() {
        if(super.getCasaDiscografica() == null && casad_key > 0){
            try{
                super.setCasaDiscografica(((CasaDiscograficaDAO)dataLayer.getDAO(CasaDiscografica.class)).getCasaDiscografica(casad_key));
            }catch (DataException e){
                Logger.getLogger(Utente_DiscoProxy.class.getName()).log(Level.SEVERE, "no disco", e);
            }
        }
        return super.getCasaDiscografica();
    }

    public void setArtistKey(int author_key) {
        this.artist_key = author_key;
        //resettiamo la cache dell'cantante
        //reset cantante cache
        super.setArtist(null);
    }

    public void setCasadiscograficaKey(int casak) {
        this.casad_key = casak;
        //resettiamo la cache dell'cantante
        //reset cantante cache
        super.setCasaDiscografica(null);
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
