package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.model.*;
import com.tortuga.collectorsite.data.proxy.CollezioneProxy;
import com.tortuga.framework.data.DAO;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataLayer;
import com.tortuga.framework.security.SecurityHelpers;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollezioneDAO_MySql extends DAO implements CollezioneDAO {
    private PreparedStatement qry_colls;
    private PreparedStatement qry_colls_by_user, qry_pub_colls_by_user;
    private PreparedStatement qry_freshes;
    private PreparedStatement qry_shared;
    private PreparedStatement gCollezioneByNome;
    private PreparedStatement gCollezioneCondiviseByNome;
    private PreparedStatement aggiungiClick, controllaClick, createClick, getClick, gMyClick;

    private PreparedStatement store_coll, store_coll_disk, store_shared;
    private PreparedStatement drop_coll, drop_disk;

    @Override
    public void init() throws DataException {
        try {
            super.init();

            this.qry_colls = connection.prepareStatement
            (
        "SELECT c.id, c.nome, c.data, c.tipo, c.id_proprietario FROM collezione c WHERE c.id = ?"
            );

            this.qry_colls_by_user = connection.prepareStatement
            (
        "SELECT c.id, c.nome, c.data, c.tipo FROM collezione c WHERE c.id_proprietario = ?"
            );

            this.qry_pub_colls_by_user = connection.prepareStatement
            (
        "SELECT c.id, c.nome, c.data, c.tipo FROM collezione c WHERE c.id_proprietario = ? AND c.tipo = 1"
            );

            this.qry_freshes = connection.prepareStatement
            (
        "SELECT c.id, c.nome, c.data, c.tipo, c.id_proprietario FROM collezione c WHERE c.tipo = ? ORDER BY c.id DESC LIMIT 15"
            );

            this.qry_shared = connection.prepareStatement
            (
        "SELECT cc.id_proprietario as idp, c.id, c.nome, c.data FROM `collezione` c " +
                "JOIN ccondivisa cc ON cc.id_collezione = c.id WHERE cc.id_u_condiviso = ?"
            );

            this.store_coll = connection.prepareStatement("INSERT INTO `collezione` (`id`, `nome`, `tipo`, `data`, `id_proprietario`) VALUES (NULL, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);

            this.store_coll_disk = connection.prepareStatement("INSERT INTO `collezione_disco` (`id`, `id_disco_utente`, `id_collezione`) VALUES (NULL, ?, ?)");

            this.store_shared = connection.prepareStatement("INSERT INTO `ccondivisa` (`id`, `id_proprietario`, `id_u_condiviso`, `id_collezione`) VALUES (NULL, ?, ?, ?)");

            gCollezioneByNome = connection.prepareStatement("SELECT * FROM collezione WHERE nome LIKE CONCAT('%',?,'%') AND tipo = 1");
            gCollezioneCondiviseByNome = connection.prepareStatement("SELECT collezione.id, collezione.nome, collezione.tipo, collezione.data, collezione.id_proprietario FROM collezione JOIN ccondivisa ON collezione.id = ccondivisa.id_collezione WHERE collezione.nome LIKE CONCAT('%',?,'%') AND ccondivisa.id_u_condiviso = ?");
            controllaClick = connection.prepareStatement("SELECT * FROM collezione_click WHERE id_collezione = ?");
            aggiungiClick = connection.prepareStatement("UPDATE collezione_click SET click = click+1 WHERE id_collezione = ?");
            createClick = connection.prepareStatement("INSERT INTO collezione_click (`id`, `id_collezione`, `click`) VALUES (NULL, ?, '1') ");
            getClick = connection.prepareStatement("SELECT * FROM collezione_click JOIN collezione ON collezione.id = collezione_click.id_collezione ORDER BY click DESC LIMIT 5");
            gMyClick = connection.prepareStatement("SELECT collezione.id as idC, collezione.nome nomeC, collezione.data, collezione.tipo, collezione.id_proprietario, collezione_click.click FROM collezione_click JOIN collezione ON collezione.id = collezione_click.id_collezione WHERE collezione.id_proprietario = ? ORDER BY click DESC LIMIT 5");


            this.drop_coll = connection.prepareStatement("DELETE FROM `collezione` WHERE `collezione`.`id` = ?");
            this.drop_disk = connection.prepareStatement("DELETE FROM `collezione_disco` WHERE `collezione_disco`.`id_disco_utente` = ? AND `collezione_disco`.`id_collezione` = ?");
        } catch (SQLException e) {
            throw new DataException("Errore nell' inizializzare il data layer");
        }
    }

    @Override
    public void destroy() throws DataException{
        try{
            this.qry_pub_colls_by_user.close();
            this.qry_colls_by_user.close();
            this.qry_colls.close();
            this.qry_freshes.close();
            this.qry_shared.close();
            gMyClick.close();
        }catch (SQLException e){}
        super.destroy();
    }

    public CollezioneDAO_MySql(DataLayer d) {
        super(d);
        this.qry_colls = null;
        this.qry_colls_by_user = null;
        this.qry_freshes = null;
        this.qry_shared = null;
    }



    @Override
    public Collezione createCollezione() {
        return new CollezioneProxy(getDataLayer());
    }

    @Override
    public void addClick(int id_collezione) {
        try{
            controllaClick.setInt(1, id_collezione);
            try(ResultSet rs = controllaClick.executeQuery()){
                if(rs.next()){
                    System.out.println("Sono in add click nell'if");
                    aggiungiClick.setInt(1, id_collezione);
                    aggiungiClick.executeUpdate();
                }else{
                    System.out.println("Sono in add click nell'else");
                    createClick.setInt(1, id_collezione);
                    createClick.executeUpdate();
                }
            }
        }catch (SQLException e){}
    }

    @Override
    public HashMap<String, Integer> getClick(){
        HashMap<String, Integer> result = new HashMap<>();

        try{
            try(ResultSet rs = getClick.executeQuery()){
                while (rs.next()){
                    result.put(rs.getString("nome"), rs.getInt("click"));
                }
            }
        }catch (SQLException e){}

        return result;
    }

    @Override
    public HashMap<Collezione, Integer> getMyClick(int myid){
        HashMap<Collezione, Integer> result = new HashMap<>();

        try{
            gMyClick.setInt(1, myid);
            try(ResultSet rs = getClick.executeQuery()){
                while (rs.next()){
                    result.put(getCollezione(rs.getInt("idC")), rs.getInt("click"));
                }
            }
        }catch (SQLException | DataException e){}

        return result;
    }

    public Collezione createCollezione(ResultSet rs) throws DataException {

        try{
            CollezioneProxy c = (CollezioneProxy) createCollezione();

            c.setKey(rs.getInt("id"));
            c.setNome(rs.getString("nome"));
            c.setDate(rs.getString("data"));
            c.setC_type(CType.getCType(rs.getString("tipo").equals("1")));
            c.setCollKey(c.getKey());

            return c;
        }catch (SQLException e){
            throw new DataException("Errore di crezione traccia in tracciaDaoMysql", e);
        }
    }

    @Override
    public Collezione getCollezione(int id) throws DataException{
        Collezione c = null;

        if(dataLayer.getCache().has(Collezione.class, id)){
            c = dataLayer.getCache().get(Collezione.class, id);
        } else {
            try {
                this.qry_colls.setInt(1, id);
                try (ResultSet rs = this.qry_colls.executeQuery()) {
                    if (rs.next()) {
                        c = createCollezione(rs);
                        c.setUtente(((PersonaDAO)dataLayer.getDAO(Persona.class)).getUtenteById(rs.getInt("id_proprietario")));
                        dataLayer.getCache().add(Collezione.class, c);
                    }
                }
            } catch (SQLException e) {
                throw new DataException("Non riesco a caricare la traccia con id: " + id + "errore : " + e);
            }
        }
        return c;
    }


    @Override
    public Map<Collezione, Utente> getFreshes(boolean type) throws DataException, SQLException {
        Map<Collezione, Utente> result = new HashMap<>();

        this.qry_freshes.setInt(1, type ? 1 : 0);

        try(ResultSet rs = this.qry_freshes.executeQuery()){
            while(rs.next()){
                result.put(getCollezione(
                        rs.getInt("id")),
                        ((PersonaDAO) dataLayer.getDAO(Persona.class)).getUtenteById(rs.getInt("id_proprietario"))
                );  //non ottimizzato ma più semplice
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }
        return result;
    }


    @Override
    public Map<Collezione, Utente> getShared(int id) throws SQLException, DataException {
        Map<Collezione, Utente> result = new HashMap<>();

        this.qry_shared.setInt(1, id);

        try(ResultSet rs = this.qry_shared.executeQuery()){
            while(rs.next()){
                result.put(getCollezione(
                                rs.getInt("id")),
                        ((PersonaDAO) dataLayer.getDAO(Persona.class)).getUtenteById(rs.getInt("idp"))
                );  //non ottimizzato ma più semplice
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }
        return result;
    }

    @Override
    public List<Collezione> getSharedByNome(String nome, int id_utente) throws DataException{
        List<Collezione> result = new ArrayList<>();
        try{
            gCollezioneCondiviseByNome.setString(1, nome);
            gCollezioneCondiviseByNome.setInt(2,id_utente);

            try(ResultSet rs = gCollezioneCondiviseByNome.executeQuery()){
                while (rs.next()){
                    result.add(getCollezione(rs.getInt("id")));
                }
            }

        }catch (SQLException e){
            throw new DataException(e);
        }
        return result;
    }

    @Override
    public void storeCollezione(Collezione c, int idp, List<Integer> l, List<String> ll) throws SQLException, DataException {
        int id = -1;

        if (c != null){
            this.store_coll.setString(1, c.getNome());
            this.store_coll.setInt(2, CType.getCTypeInt(c.getC_type()));
            this.store_coll.setDate(3, Date.valueOf(java.time.LocalDate.now()));
            this.store_coll.setInt(4, idp);

            if(this.store_coll.executeUpdate() == 1){
                ResultSet keys = this.store_coll.getGeneratedKeys();
                if (keys.next())
                {
                    id = keys.getInt(1);
                    if(!l.isEmpty()){
                        for (Integer i : l)
                        {
                            this.store_coll_disk.setInt(1, i);
                            this.store_coll_disk.setInt(2, id);
                            this.store_coll_disk.executeUpdate();
                        }
                    }

                }
            }
        }


        if (!ll.isEmpty() && id != -1) {
            for (String uname : ll) {
                Utente u = ((PersonaDAO) dataLayer.getDAO(Persona.class)).getUtenteByUname(uname);
                this.store_shared.setInt(1, idp);
                this.store_shared.setInt(2, u.getKey());
                this.store_shared.setInt(3, id);
                this.store_shared.executeUpdate();
            }
        }
    }

    @Override
    public void deleteCollezione(int id) throws SQLException, DataException {
        if (id > 0){
            this.drop_coll.setInt(1, id);
            this.drop_coll.execute();
        }
    }


    @Override
    public void addDisk(int idp, List<Integer> l) throws SQLException, DataException {
        for (Integer i : l)
        {
            this.store_coll_disk.setInt(1, i);
            this.store_coll_disk.setInt(2, idp);
            this.store_coll_disk.executeUpdate();
        }
    }


    @Override
    public void dropDiscoCollezione(int ids, int idc) throws SQLException, DataException {
        if (ids > 0 && idc > 0){
            this.drop_disk.setInt(1, ids);
            this.drop_disk.setInt(2, idc);
            this.drop_disk.executeUpdate();
        }
    }

    @Override
    public List<Collezione> getCollezioniByUser(int id) throws SQLException, DataException {
        List<Collezione> result = new ArrayList<>();

        this.qry_colls_by_user.setInt(1, id);

        try(ResultSet rs = this.qry_colls_by_user.executeQuery()){
            while(rs.next()){
                result.add(getCollezione(rs.getInt("id")));  //non ottimizzato ma più semplice
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }

        return result;
    }


    @Override
    public List<Collezione> getCollezioniPublicsByUser(int id) throws SQLException, DataException {
        List<Collezione> result = new ArrayList<>();

        this.qry_pub_colls_by_user.setInt(1, id);

        try(ResultSet rs = this.qry_pub_colls_by_user.executeQuery()){
            while(rs.next()){
                result.add(getCollezione(rs.getInt("id")));  //non ottimizzato ma più semplice
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }

        return result;
    }

    @Override
    public List<Collezione> getCollezioniByNome(String nome) throws DataException {
        List<Collezione> result = new ArrayList<>();
        try{
            gCollezioneByNome.setString(1, nome);

            try(ResultSet rs = gCollezioneByNome.executeQuery()){
                while(rs.next()){
                    result.add(getCollezione(rs.getInt("id")));
                }
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }

        return result;
    }
}
