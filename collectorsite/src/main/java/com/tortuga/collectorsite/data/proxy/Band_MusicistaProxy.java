package com.tortuga.collectorsite.data.proxy;

import com.tortuga.collectorsite.data.impl.Band_Musicista;
import com.tortuga.collectorsite.data.model.Band;
import com.tortuga.collectorsite.data.model.Musicista;
import com.tortuga.collectorsite.data.model.Ruolo;
import com.tortuga.framework.data.DataItemProxy;
import com.tortuga.framework.data.DataLayer;

public class Band_MusicistaProxy extends Band_Musicista implements DataItemProxy {

   protected boolean modified;
   protected DataLayer dataLayer;

   public Band_MusicistaProxy(DataLayer d){
       this.dataLayer = d;
       this.modified = false;
   }

    @Override
    public void setKey(Integer key){
        super.setKey(key);
        this.modified = true;
    }



    @Override
    public void setRuolo(Ruolo ruolo) {
        super.setRuolo(ruolo);
        this.modified = true;
    }

    @Override
    public void setBand(Band band) {
        super.setBand(band);
        this.modified = true;
    }

    @Override
    public void setMusicista(Musicista musicista) {
       super.setMusicista(musicista);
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
