package com.tortuga.collectorsite.data.dao;


import com.tortuga.collectorsite.data.model.*;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataLayer;

import javax.sql.DataSource;
import java.sql.SQLException;

/**
 *
 * @author Giuseppe Della Penna
 */
public class CollectorSiteDataLayer extends DataLayer {

    public CollectorSiteDataLayer(DataSource datasource) throws SQLException {
        super(datasource);
    }

    @Override
    public void init() throws DataException {
        //registriamo i nostri dao
        //register our daos
        bandDAO(Band.class, new BandDAO_MySql(this));
        casaDiscograficaDAO(CasaDiscografica.class, new CasaDiscograficaDAO_MySql(this));
        collezioneDAO(Collezione.class, new CollezioneDAO_MySql(this));
        personaDAO(Persona.class, new PersonaDAO_MySql(this));
        tracciaDAO(Traccia.class, new TracciaDAO_MySql(this));
        discoDAO(Disco.class, new DiscoDAO_MySql(this));
        artistaHelperDAO(Object.class, new ArtistaHelperDAO_MySql(this));
    }

    //helpers
    public ArtistaHelperDAO getArtistaHelperDAO() {
        return (ArtistaHelperDAO) getDAO(Object.class);
    }
    public BandDAO getBandDAO() {
        return (BandDAO) getDAO(Band.class);
    }

    public PersonaDAO getPersonaDAO() {
        return (PersonaDAO) getDAO(Persona.class);
    }

    public DiscoDAO getDiscoDAO(){return (DiscoDAO) getDAO(Disco.class);}

    public CasaDiscograficaDAO getCasaDiscograficADAO() {
        return (CasaDiscograficaDAO) getDAO(CasaDiscografica.class);
    }

    public CollezioneDAO getCollezioneDAO() {
        return (CollezioneDAO) getDAO(Collezione.class);
    }


    public TracciaDAO getTracciaDAO(){return (TracciaDAO) getDAO(Traccia.class);}



}
