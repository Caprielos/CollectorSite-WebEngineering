package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.model.Cantante;
import com.tortuga.collectorsite.data.model.Musicista;
import com.tortuga.collectorsite.data.model.Traccia;
import com.tortuga.framework.data.DataException;

import javax.xml.crypto.Data;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface TracciaDAO {
    Traccia createTraccia();
    Traccia getTraccia(int id) throws DataException;
    List<Traccia> getTracce() throws DataException;

    List<Traccia> getTracce(String nome) throws DataException;
    void storeTraccia(Traccia traccia) throws DataException;

    int storeTraccia(Map<String, Object> m, int iddisk) throws DataException, SQLException;

    void storeTracciaMusicista(int idtrack, List<Integer> ida) throws DataException, SQLException;

    void storeFeat(int idtrack, List<Integer> idf) throws DataException, SQLException;

}
