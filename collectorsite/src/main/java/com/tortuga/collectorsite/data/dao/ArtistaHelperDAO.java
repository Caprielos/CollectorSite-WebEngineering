package com.tortuga.collectorsite.data.dao;

import com.tortuga.framework.data.DataException;

import java.util.HashMap;
import java.util.List;

public interface ArtistaHelperDAO {

    void addClick(int id_artista);

    HashMap<String ,Integer> getClick();
    Object getArtista(int id_artista) throws DataException;

    List<Object> getArtisti(int id_traccia) throws DataException;

}
