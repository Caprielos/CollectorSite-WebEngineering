package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.model.Collezione;
import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.data.DataException;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface CollezioneDAO {
    Collezione createCollezione();

    void addClick(int id_collezione);

    HashMap<String ,Integer> getClick();

    HashMap<Collezione ,Integer> getMyClick(int myid);

    Collezione getCollezione(int id) throws DataException;

    Map<Collezione, Utente> getFreshes(boolean type) throws DataException, SQLException;

    void deleteCollezione(int id) throws SQLException, DataException;

    void dropDiscoCollezione(int ids, int idc) throws SQLException, DataException;

    List<Collezione> getCollezioniByUser(int id) throws SQLException, DataException;

    List<Collezione> getCollezioniPublicsByUser(int id) throws SQLException, DataException;

    Map<Collezione, Utente> getShared(int id) throws SQLException, DataException;

    List<Collezione> getSharedByNome(String nome, int id_utente) throws DataException;

    List<Collezione> getCollezioniByNome(String nome) throws DataException;
    void storeCollezione(Collezione c, int idp, List<Integer> l, List<String> ll) throws SQLException, DataException;

    void addDisk(int idp, List<Integer> l) throws SQLException, DataException;
}
