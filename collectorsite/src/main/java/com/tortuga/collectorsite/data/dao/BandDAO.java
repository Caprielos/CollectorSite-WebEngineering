package com.tortuga.collectorsite.data.dao;
import com.tortuga.collectorsite.data.impl.BandImpl;
import com.tortuga.collectorsite.data.model.Band;
import com.tortuga.framework.data.DataException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface BandDAO {
    //metodo "factory" che permettono di creare
    //e inizializzare opportune implementazioni
    //delle interfacce del modello dati, nascondendo
    //all'utente tutti i particolari
    //factory method to create and initialize
    //suitable implementations of the data model interfaces,
    //hiding all the implementation details

    Band createBand();

    void storeBand(Band band) throws DataException, SQLException;
    Map<Integer, Boolean> storeBand(Map<String, Object> m) throws DataException, SQLException;

    int storeBandArtista(Map<String, Object> m) throws DataException, SQLException;

    void storeBandAssoc(int id_band, Map<Integer, Integer> aids)throws DataException, SQLException;
    Band getBand(int id) throws SQLException, DataException;

    List<Band> getBands();

    List<Band> getBands(String nome) throws DataException;
}
