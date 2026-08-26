package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.model.CasaDiscografica;
import com.tortuga.collectorsite.data.proxy.CasaDiscograficaProxy;
import com.tortuga.framework.data.DAO;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataLayer;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Map;

public class CasaDiscograficaDAO_MySql extends DAO implements CasaDiscograficaDAO {

    private PreparedStatement qry_cd;

    private PreparedStatement store_cd, check_cd;

    public CasaDiscograficaDAO_MySql(DataLayer d) {
        super(d);
        this.qry_cd = null;
    }

    @Override
    public void init() throws DataException {
        try {
            super.init();

            this.qry_cd = connection.prepareStatement("SELECT * FROM casadiscografica c WHERE c.id = ?");

            this.store_cd = connection.prepareStatement("INSERT INTO `casadiscografica` (`id`, `nome`, `logo`) VALUES (NULL, ?, ?)", Statement.RETURN_GENERATED_KEYS);

            this.check_cd = connection.prepareStatement("SELECT * FROM casadiscografica c WHERE c.nome = ?");
        } catch (SQLException e) {
            throw new DataException("Error in init ps of casadiscograficaDAO impl");
        }
    }

    @Override
    public void destroy() throws DataException {
        super.destroy();
        try {
            this.qry_cd.close();

            this.store_cd.close();

            this.check_cd.close();

        } catch (SQLException e) {
            throw new DataException("Error in close all ps of casadiscograficaDAO impl");
        }
    }

    @Override
    public CasaDiscografica createCasaDiscografica() {
        return new CasaDiscograficaProxy(getDataLayer());
    }

    public CasaDiscografica createCasaDiscografica(ResultSet rs) throws DataException {
        try{
            CasaDiscograficaProxy cd = (CasaDiscograficaProxy) createCasaDiscografica();

            cd.setKey(rs.getInt("ID"));
            cd.setNome(rs.getString("nome"));
            cd.setLogo(rs.getString("logo"));

            return cd;
        }catch (SQLException e){
            throw new DataException("Errore di crezione traccia in tracciaDaoMysql", e);
        }
    }

    @Override
    public CasaDiscografica getCasaDiscografica(int idcasadiscografica) throws DataException {
        CasaDiscografica cd = null;

        if(dataLayer.getCache().has(CasaDiscografica.class, idcasadiscografica)){
            cd = dataLayer.getCache().get(CasaDiscografica.class, idcasadiscografica);
        } else {
            try{
                this.qry_cd.setInt(1, idcasadiscografica);
                try(ResultSet rs = this.qry_cd.executeQuery()){
                    if(rs.next()){
                        cd = createCasaDiscografica(rs);
                        dataLayer.getCache().add(CasaDiscografica.class, cd);
                    }
                }
            }catch (SQLException e){throw new DataException("Non riesco a caricare la traccia con id: " + idcasadiscografica + "errore : " + e);}
        }

        return cd;
    }

    @Override
    public List<CasaDiscografica> getCaseDiscografiche() {
        return null;
    }


    @Override
    public int storeCasadiscografica(Map<String, Object> m) throws DataException, SQLException {
        this.check_cd.setString(1, (String) m.get("casadiscografica"));
        try(ResultSet rs = this.check_cd.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("id");
            } else {
                this.store_cd.setString(1, (String) m.get("casadiscografica"));
                this.store_cd.setString(2, PathUtils.get((String) m.get("logo")));

                if (this.store_cd.executeUpdate() == 1) {
                    ResultSet keys = this.store_cd.getGeneratedKeys();
                    if (keys.next())
                        return keys.getInt(1);
                }
            }

        }

        return -1;
    }
}
