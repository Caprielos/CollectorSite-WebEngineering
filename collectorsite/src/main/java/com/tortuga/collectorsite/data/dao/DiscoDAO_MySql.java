package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.impl.Utente_Disco;
import com.tortuga.collectorsite.data.model.*;
import com.tortuga.collectorsite.data.proxy.DiscoProxy;
import com.tortuga.collectorsite.data.proxy.Utente_DiscoProxy;
import com.tortuga.framework.data.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DiscoDAO_MySql extends DAO implements DiscoDAO{

    private PreparedStatement gDiscoById, gDiscoByTrack;

    private PreparedStatement gUtenteDiscoById, gUtenteDiscoByUtenteId, gTracceByDiscoId, gDischiByArtista;

    private PreparedStatement qry_dischi, qry_dischi2, qry_dischiByName;

    private PreparedStatement qry_du, qry_du2, qry_du3;

    private PreparedStatement check_disk, store_disk, store_user_disk, store_assoc_band_disco;



    public DiscoDAO_MySql(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException {
        try{
            super.init();

            gTracceByDiscoId = connection.prepareStatement("SELECT * FROM disco_traccia dt WHERE dt.id_disco = ?");

            gDischiByArtista = connection.prepareStatement("SELECT * FROM disco_artista WHERE id_artista = ?");

            gDiscoById = connection.prepareStatement
            (
        "SELECT * FROM disco d " +
              "JOIN disco_traccia dt ON dt.id_disco = d.id " +
              "JOIN traccia t ON t.id = dt.id_traccia " +
              "WHERE d.id = ?"
            );

            gDiscoByTrack = connection.prepareStatement
            (
        "SELECT * FROM disco d " +
                "JOIN disco_traccia dt ON dt.id_disco = d.id " +
                "JOIN traccia t ON t.id = dt.id_traccia " +
                "WHERE t.id = ?"
            );

            gUtenteDiscoById= connection.prepareStatement("SELECT * FROM utente_disco WHERE id = ?");
            gUtenteDiscoByUtenteId = connection.prepareStatement("SELECT * FROM utente_disco WHERE utente_disco.id_utente = ?");





            this.qry_dischi = connection.prepareStatement("SELECT cd.id_disco_utente FROM collezione_disco cd WHERE cd.id_collezione = ?");

            this.qry_dischiByName = connection.prepareStatement("SELECT * FROM disco d WHERE d.titolo LIKE CONCAT('%',?,'%')");

            this.qry_dischi2 = connection.prepareStatement
            (
            "SELECT d.id, d.titolo, d.durata, d.genere, d.copertina, d.anno, d.barcode, d.retro, d.libretto, " +
                    "d.id_casa, da.id_artista FROM utente_disco ud " +
                    "JOIN disco d ON ud.id_disco = d.id " +
                    "JOIN disco_artista da ON ud.id_disco = da.id_disco " +
                    "JOIN casadiscografica cd ON d.id_casa = cd.id " +
                    "WHERE ud.id_disco = ?"
            );

            this.qry_du = connection.prepareStatement("SELECT * FROM utente_disco ud WHERE ud.id = ?");

            this.qry_du2 = connection.prepareStatement("SELECT cd.id_disco_utente FROM collezione_disco cd WHERE cd.id_collezione = ?");

            this.qry_du3 = connection.prepareStatement("SELECT ud.id, ud.id_disco FROM utente_disco ud WHERE ud.id_utente = ?");

            this.store_disk = connection.prepareStatement("INSERT INTO `disco` (`id`, `titolo`, `durata`, `genere`, `copertina`, `anno`, `barcode`, `retro`, `libretto`, `id_casa`) " +
                    "VALUES (NULL, ?, ?, ?, ?, ?, ?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS);

            this.store_user_disk = connection.prepareStatement("INSERT INTO `utente_disco` (`id`, `quantita`, `commento`, `valore`, `stato`, `id_utente`, `id_disco`) " +
                    "VALUES (NULL, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);

            this.store_assoc_band_disco = connection.prepareStatement("INSERT INTO `disco_artista` (`id`, `id_disco`, `id_artista`) " +
                    "VALUES (NULL, ?, ?);");

            this.check_disk = connection.prepareStatement("SELECT * FROM disco d WHERE d.titolo = ?");

        }catch (SQLException e){
            throw new DataException("Errore nell'inizializzare il data layer", e);
        }
    }

    @Override
    public void destroy() throws DataException {
        try {
            this.gDiscoById.close();
            this.gDiscoByTrack.close();
            this.gDischiByArtista.close();
            this.gUtenteDiscoById.close();

            this.gUtenteDiscoByUtenteId.close();
            this.gTracceByDiscoId.close();
            this.qry_dischi.close();
            this.qry_dischi2.close();

            this.qry_dischiByName.close();
            this.qry_du.close();
            this.qry_du2.close();
            this.qry_du3.close();

            this.check_disk.close();
            this.store_disk.close();
            this.store_user_disk.close();
            this.store_assoc_band_disco.close();

        } catch (SQLException ex) {
            //
        }
        super.destroy();
    }

    @Override
    public Disco createDisco() {
        return new DiscoProxy(getDataLayer());
    }

    private DiscoProxy createDisco(ResultSet rs) throws DataException{
        try{
            DiscoProxy d = (DiscoProxy) createDisco();
            d.setKey(rs.getInt("id"));
            d.setTitolo(rs.getString("titolo"));
            d.setDurata(rs.getDouble("durata"));
            d.setGenere(Genere.getById(rs.getInt("genere")));
            d.setCopertina(rs.getString("copertina"));
            d.setAnno(rs.getString("anno"));
            d.setBarcode(rs.getString("barcode"));
            d.setRetro(rs.getString("retro"));
            d.setLibretto(rs.getString("libretto"));
            d.setArtistKey(rs.getInt("id_artista"));
            d.setCasadiscograficaKey(rs.getInt("id_casa"));
            return d;
        }catch (SQLException e) {throw new DataException("Non riesco a creare il disco dal result set");}
    }

    @Override
    public Disco getDisco(int id) throws DataException {
        Disco d = null;
        if(dataLayer.getCache().has(Disco.class, id)){
            d = dataLayer.getCache().get(Disco.class, id);
        }else {
            try {
                this.qry_dischi2.setInt(1, id);
                try (ResultSet rs = this.qry_dischi2.executeQuery()) {
                    if (rs.next()) {
                        d = createDisco(rs);
                        dataLayer.getCache().add(Disco.class, d);
                    }
                }
            } catch (SQLException e) {
                throw new DataException("Non trovo nessun disco con id = " + id);
            }
        }

        return d;
    }

    @Override
    public List<Disco> getDischiByTitolo(String name) throws DataException, SQLException {
        List<Disco> result = new ArrayList<>();

        this.qry_dischiByName.setString(1, name);

        try(ResultSet rs = this.qry_dischiByName.executeQuery()){
            while(rs.next()){
                result.add(getDisco(rs.getInt("id")));  //non ottimizzato ma più semplice
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }

        return result;
    }

    @Override
    public List<Disco> getDischiByArtista(int id_artista) throws DataException, SQLException {
        List<Disco> result = new ArrayList<>();
        gDischiByArtista.setInt(1, id_artista);
        try(ResultSet rs = gDischiByArtista.executeQuery()){
            while (rs.next()){
                result.add(getDisco(rs.getInt("id_disco")));
            }
        }catch (SQLException e){
            throw new DataException("Non riesco a caricare le traccie per artista con id: " + id_artista, e);
        }
        return result;
    }


    @Override
    public Disco getDisco(Traccia traccia) throws DataException, SQLException {
        Disco d = null;
//TODO sbagliato, di rifare
        if(dataLayer.getCache().has(Disco.class, traccia.getKey())){
            d = dataLayer.getCache().get(Disco.class, traccia.getKey());
        }else {
            gDiscoByTrack.setInt(1, traccia.getKey());
            try (ResultSet rs = gDiscoByTrack.executeQuery()){
                System.out.println("Resultset: " + rs.toString());
                if(rs.next()){
                    d = createDisco(rs);
                    dataLayer.getCache().add(Disco.class, d);
                }
            } catch (SQLException e) {
                throw new DataException("Non trovo nessun disco con id = " + traccia.getKey());
            }
        }

        return d;
    }

    @Override
    public <O> List<Disco> dischiArtista(O o) throws DataException {
        int k = -1;
        if (o instanceof Musicista)
            k = ((Musicista) o).getKey();
        else if (o instanceof Cantante)
            k = ((Cantante) o).getKey();
        else if (o instanceof Band)
            k = ((Band) o).getKey();
        else throw new DataException("PASSA I PARAMETRI GIUSTI");

        ArrayList<Disco> d = null;

        if (k != -1)
            if (dataLayer.getCache().has(Disco.class, k)) {
                //d = dataLayer.getCache().get(Disco.class, k);
            } else {
                d = new ArrayList<>();
                try {
                    gDiscoByTrack.setInt(1, k);
                } catch (SQLException e) {
                    throw new DataException("Non trovo nessun disco con id = " + k);
                }
            }

        return d;
    }


    @Override
    public List<Traccia> getTracce(int id_disco) throws DataException, SQLException {

        List<Traccia> result = new ArrayList<>();

        this.gTracceByDiscoId.setInt(1, id_disco);

        try(ResultSet rs = gTracceByDiscoId.executeQuery()){

            while(rs.next()){
                result.add(((TracciaDAO) dataLayer.getDAO(Traccia.class)).getTraccia(rs.getInt("id_traccia")));
            }

        }catch (SQLException e) {throw new DataException("Non riescoa  caricare le tracce per disco con id: " + id_disco);}

        return result;
    }

    // discoutente



    @Override
    public List<Disco> getDischi(int id) throws DataException, SQLException {
        List<Disco> result = new ArrayList<>();

        this.qry_dischi.setInt(1, id);

        try(ResultSet rs = this.qry_dischi.executeQuery()){
            while(rs.next()){
                result.add(getDisco(rs.getInt("id")));  //non ottimizzato ma più semplice
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }

        return result;
    }

    @Override
    public int storeDisco(Map<String, Object> m) throws DataException, SQLException {
        this.check_disk.setString(1, (String) m.get("titolo"));
        try(ResultSet rs = this.check_disk.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("id");
            } else {
                this.store_disk.setString(1, (String) m.get("titolo"));
                this.store_disk.setDouble(2, (Double) m.get("durata"));
                this.store_disk.setInt(3, (Integer) m.get("genere"));
                this.store_disk.setString(4, PathUtils.get((String) m.get("copertina")));
                this.store_disk.setString(5, (String) m.get("anno"));
                this.store_disk.setString(6, (String) m.get("barcode"));
                this.store_disk.setString(7,  PathUtils.get((String) m.get("retro")));
                this.store_disk.setString(8,  PathUtils.get((String) m.get("libretto")));
                this.store_disk.setInt(9, (Integer) m.get("casaid"));

                if (this.store_disk.executeUpdate() == 1) {
                    ResultSet keys = this.store_disk.getGeneratedKeys();
                    if (keys.next()) {
                        int did = keys.getInt(1);
                        this.store_assoc_band_disco.setInt(1, did);
                        this.store_assoc_band_disco.setInt(2, (Integer) m.get("idband"));

                        this.store_assoc_band_disco.executeUpdate();

                        return did;
                    }
                }
            }
        }

        return -1;
    }


    // ########################## UTENTE_DISCO SECTION #####################


    @Override
    public int storeDiscoUtente(Map<String, Object> m) throws DataException, SQLException {
        this.store_user_disk.setInt(1, (Integer) m.get("copie"));
        this.store_user_disk.setString(2, (String) m.get("commento"));
        this.store_user_disk.setDouble(3, (Double) m.get("valore"));
        this.store_user_disk.setInt(4, (Integer) m.get("stato"));
        this.store_user_disk.setInt(5, (Integer) m.get("userid"));
        this.store_user_disk.setInt(6, (Integer) m.get("diskid"));

        if(this.store_user_disk.executeUpdate() == 1) {
            ResultSet keys = this.store_user_disk.getGeneratedKeys();
            if (keys.next())
                return keys.getInt(1);
        }

        return -1;
    }

    @Override
    public Utente_Disco createUtenteDisco() {
        return new Utente_DiscoProxy(getDataLayer());
    }

    public Utente_Disco createUtenteDisco(ResultSet rs) throws DataException{
        try{
            Utente_DiscoProxy udp = (Utente_DiscoProxy) createUtenteDisco();
            udp.setKey(rs.getInt("id"));
            udp.setDiscoKey(rs.getInt("id_disco"));
            udp.setCommento(rs.getString("commento"));
            udp.setStato(Stato.getById(rs.getInt("stato")));
            udp.setValore((double)rs.getFloat("valore"));
            udp.setQuantita(rs.getInt("quantita"));
            udp.setUtenteKey(rs.getInt("id_utente"));
            return udp;
        }catch (SQLException e){
            throw new DataException("Non riesco a creare il disco appartenente a utente");
        }
    }

    @Override
    public Utente_Disco getUtenteDisco(int id) throws DataException {
        Utente_Disco d = null;

        if(dataLayer.getCache().has(Utente_Disco.class, id)){
            d = dataLayer.getCache().get(Utente_Disco.class, id);
        }else {
            try {
                this.qry_du.setInt(1, id);
                try (ResultSet rs = this.qry_du.executeQuery()) {
                    if (rs.next()) {
                        d = createUtenteDisco(rs);
                        dataLayer.getCache().add(Utente_Disco.class, d);
                    }
                }
            } catch (SQLException e) {
                throw new DataException("Non trovo nessun disco con id = " + id);
            }
        }

        return d;
    }

    @Override
    public List<Utente_Disco> getUtenteDischiByColl(int id) throws DataException, SQLException {
        List<Utente_Disco> result = new ArrayList<>();

        this.qry_du2.setInt(1, id);

        try(ResultSet rs = this.qry_du2.executeQuery()){
            while(rs.next()){
                result.add(getUtenteDisco(rs.getInt("id_disco_utente")));
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }

        return result;
    }

    @Override
    public List<Utente_Disco> getUtenteDischiByUId(int id) throws DataException, SQLException {
        List<Utente_Disco> result = new ArrayList<>();

        this.qry_du3.setInt(1, id);

        try(ResultSet rs = this.qry_du3.executeQuery()){
            while(rs.next()){
                result.add(getUtenteDisco(rs.getInt("id")));
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }

        return result;
    }


    @Override
    public Utente_Disco getUtenteDiscoByUtente(int id) throws DataException{
        Utente_Disco ud = null;
        try{
            gUtenteDiscoByUtenteId.setInt(1, id);
            try(ResultSet rs = gUtenteDiscoByUtenteId.executeQuery()){
                if (rs.next()){
                    int idud = rs.getInt("id");
                    if(dataLayer.getCache().has(Utente_Disco.class, idud)){
                        ud = dataLayer.getCache().get(Utente_Disco.class, idud);
                    }else{
                        ud = createUtenteDisco(rs);
                        dataLayer.getCache().add(Utente_Disco.class, ud);
                    }
                }
            }
        }catch (SQLException e){}

        return ud;
    }




}
