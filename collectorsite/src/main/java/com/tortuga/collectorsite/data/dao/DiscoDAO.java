package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.impl.Utente_Disco;
import com.tortuga.collectorsite.data.model.Disco;
import com.tortuga.collectorsite.data.model.Traccia;
import com.tortuga.framework.data.DataException;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface DiscoDAO {

    Disco createDisco();
    Disco getDisco(int id) throws DataException;
    List<Disco> getDischiByTitolo(String name) throws DataException, SQLException;
    List<Disco> getDischiByArtista(int id_artista) throws DataException, SQLException;
    Disco getDisco(Traccia traccia) throws DataException, SQLException;
    <O> List<Disco> dischiArtista(O object) throws DataException; //uso object così capisco se è band o autore o musicista
    List<Disco> getDischi(int id) throws DataException, SQLException;

    int storeDisco(Map<String, Object> m) throws DataException, SQLException;

    int storeDiscoUtente(Map<String, Object> m) throws DataException, SQLException;

    Utente_Disco createUtenteDisco();
    Utente_Disco getUtenteDisco(int id) throws DataException;

    List<Utente_Disco> getUtenteDischiByColl(int id) throws DataException, SQLException;

    List<Utente_Disco> getUtenteDischiByUId(int id) throws DataException, SQLException;

    Utente_Disco getUtenteDiscoByUtente(int id) throws DataException;

    List<Traccia> getTracce(int id_disco) throws DataException, SQLException;

}
