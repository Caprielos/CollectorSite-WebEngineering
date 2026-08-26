package com.tortuga.collectorsite.data.impl;


import com.tortuga.collectorsite.data.model.Band;
import com.tortuga.collectorsite.data.model.Musicista;
import com.tortuga.collectorsite.data.model.Ruolo;
import com.tortuga.framework.data.DataItemImpl;

public class Band_Musicista extends DataItemImpl<Integer> {
    private Ruolo ruolo;
    private Band band;
    private Musicista musicista;

    public Ruolo getRuolo() {
        return this.ruolo;
    }

    public void setRuolo(Ruolo ruolo) {
        this.ruolo = ruolo;
    }

    public Band getBand() {
        return band;
    }

    public void setBand(Band band) {
        this.band = band;
    }

    public Musicista getMusicista() {
        return musicista;
    }

    public void setMusicista(Musicista musicista) {
        this.musicista = musicista;
    }
}
