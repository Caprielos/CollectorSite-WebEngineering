package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.impl.CasaDiscograficaImpl;
import com.tortuga.collectorsite.data.model.CasaDiscografica;
import com.tortuga.framework.data.DataException;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface CasaDiscograficaDAO {

    CasaDiscografica createCasaDiscografica();

    CasaDiscografica getCasaDiscografica(int idcasadiscografica) throws DataException;

    List<CasaDiscografica> getCaseDiscografiche();

    int storeCasadiscografica(Map<String, Object> m) throws DataException, SQLException;
}
