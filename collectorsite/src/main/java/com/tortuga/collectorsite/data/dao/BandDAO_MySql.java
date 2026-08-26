package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.model.*;
import com.tortuga.collectorsite.data.proxy.BandProxy;
import com.tortuga.framework.data.DAO;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataLayer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class BandDAO_MySql extends DAO implements BandDAO {

    private PreparedStatement qry_band;
    private PreparedStatement qry_members;

    private PreparedStatement gBandByNome;

    private PreparedStatement qry_iband_step1; // aka qry for band and others like musician, singer, band_member
    private PreparedStatement qry_iband_step2;

    private PreparedStatement store_band, store_band_assoc, check_band;

    public BandDAO_MySql(DataLayer d) {
        super(d);
        this.qry_band = null;
        this.qry_members = null;

        this.qry_iband_step1 = null;
        this.qry_iband_step2 = null;
    }

    @Override
    public void init() throws DataException {
        try {
            super.init();

            this.qry_band = connection.prepareStatement
            (
        "SELECT a.id, a.nomearte, a.nome, a.cognome, a.genere, a.tipo FROM artista a " +
                " WHERE a.id = ?;"
            );

            this.qry_members = connection.prepareStatement
            (
        "SELECT a.id, a.nomearte, a.nome, a.cognome, a.genere, a.tipo, bm.ruolo FROM artista a " +
                "JOIN band_musicista bm ON bm.id_band = a.id " +
                "WHERE a.id = ?;"
            );



            this.qry_iband_step2 = connection.prepareStatement
            (
            "INSERT INTO band_musicista (ruolo, id_band, id_musicista)" +
                  "VALUES (?, ?, ?)"
            );

            gBandByNome = connection.prepareStatement("SELECT * FROM artista WHERE nomearte LIKE CONCAT('%',?,'%') AND tipo = 'BAND' ");


            this.store_band = connection.prepareStatement("INSERT INTO artista (id, nomearte, nome, cognome, genere, tipo) " +
                    "VALUES (NULL, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);

            this.store_band_assoc = connection.prepareStatement("INSERT INTO `band_musicista` (`id`, `ruolo`, `id_band`, `id_musicista`) VALUES (NULL, ?, ?, ?);");

            this.check_band = connection.prepareStatement("SELECT * FROM artista a WHERE a.nomearte = ? ");

        } catch (SQLException e) {
            throw new DataException("Errore nell' inizializzare il data layer");
        }
    }

    @Override
    public void destroy() throws DataException {
        super.destroy();
        try {
            this.qry_band.close();
            this.qry_members.close();

            this.gBandByNome.close();

            this.qry_iband_step1.close();
            this.qry_iband_step2.close();

            this.store_band.close();
            this.store_band_assoc.close();
            this.check_band.close();

        } catch (SQLException ignored) {}

    }

    @Override
    public Band createBand() {
        return new BandProxy(getDataLayer());
    }

    @Override
    public void storeBand(Band band) throws DataException {
        try {
            if (!(band.getKey() != null && band.getKey() > 0)) {
                this.qry_iband_step1.setString(1, band.getNomearte());
                this.qry_iband_step1.setNull(2, Types.VARCHAR);
                this.qry_iband_step1.setNull(3, Types.VARCHAR);
                this.qry_iband_step1.setInt(4, band.getGenere().ordinal());
                this.qry_iband_step1.setString(5, ArtistaType.BAND.toString().toUpperCase());

                if (this.qry_iband_step1.execute())
                {
                    for (Musicista m : band.getMusicista())
                    {
                        this.qry_iband_step1.setString(1, m.getNomearte());
                        this.qry_iband_step1.setString(2, m.getNome());
                        this.qry_iband_step1.setString(3, m.getCognome());
                        this.qry_iband_step1.setInt(4, m.getGenere().ordinal());
                        this.qry_iband_step1.setString(5, ArtistaType.MUSICISTA.toString().toUpperCase());

                        if (!this.qry_iband_step1.execute()) throw new SQLException("err");
                    }

                    Cantante c = band.getCantante();
                    this.qry_iband_step1.setString(1, c.getNomearte());
                    this.qry_iband_step1.setString(2, c.getNome());
                    this.qry_iband_step1.setString(3, c.getCognome());
                    this.qry_iband_step1.setInt(4, c.getGenere().ordinal());
                    this.qry_iband_step1.setString(5, ArtistaType.CANTANTE.toString().toUpperCase());

                    if (!this.qry_iband_step1.execute()) throw new SQLException("err");
                }
            }
        }  catch (SQLException ex) {
            throw new DataException("Non riesco a salvare la nuova traccia", ex);
        }
    }


    @Override
    public Map<Integer, Boolean> storeBand(Map<String, Object> m) throws DataException, SQLException {
        this.check_band.setString(1, (String) m.get("bandnome"));
        try(ResultSet rs = this.check_band.executeQuery()) {
            if (rs.next()) {
                Map<Integer, Boolean> res = new TreeMap<>();
                res.put(rs.getInt("id"), false);
                return res;
            } else {
                this.store_band.setString(1, (String) m.get("bandnome"));
                this.store_band.setNull(2, Types.VARCHAR);
                this.store_band.setNull(3, Types.VARCHAR);
                this.store_band.setInt(4, (Integer) m.get("bandgenere"));
                this.store_band.setString(5, ArtistaType.BAND.toString().toUpperCase());

                if (this.store_band.executeUpdate() == 1) {
                    ResultSet keys = this.store_band.getGeneratedKeys();
                    if (keys.next()){
                        Map<Integer, Boolean> res = new TreeMap<>();
                        res.put(rs.getInt("id"), true);
                        return res;
                    }
                }
            }
        }

        return new TreeMap<>();
    }

    @Override
    public int storeBandArtista(Map<String, Object> m) throws DataException, SQLException {
        this.check_band.setString(1, (String) m.get("nomearte"));
        try(ResultSet rs = this.check_band.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            } else {
                this.store_band.setString(1, (String) m.get("nomearte"));
                this.store_band.setString(2, (String) m.get("nome"));
                this.store_band.setString(3, (String) m.get("cognome"));
                this.store_band.setInt(4, (Integer) m.get("genere"));
                this.store_band.setString(5, ArtistaType.MUSICISTA.toString().toUpperCase());

                if (this.store_band.executeUpdate() == 1) {
                    ResultSet keys = this.store_band.getGeneratedKeys();
                    if (keys.next())
                        return keys.getInt(1);
                }
            }
        }

        return -1;
    }

    public void storeBandAssoc(int id_band, Map<Integer, Integer> aids) throws DataException, SQLException {
        for (Map.Entry<Integer, Integer> entry : aids.entrySet()){
            this.store_band_assoc.setInt(1, entry.getValue());
            this.store_band_assoc.setInt(2, id_band);
            this.store_band_assoc.setInt(3, entry.getKey());

            this.store_band_assoc.executeUpdate();

        }



    }

    public Band createBand(ResultSet rs) throws DataException {
        BandProxy t;

        try{
            t = (BandProxy) createBand();

            t.setKey(rs.getInt("id"));
            t.setGenere(Genere.getById(rs.getInt("genere")));
            t.setNomearte(rs.getString("nomearte"));
            System.out.println("Nomearte da RS = " + rs.getString("nomearte"));
            System.out.println("Nomearte da t = " + t.getNomearte());

        }catch (SQLException e){
            throw new DataException("Errore di crezione band in bandDaoMysql", e);
        }

        return t;
    }



    @Override
    public Band getBand(int id) throws SQLException, DataException {
        Band b = null;

        if(dataLayer.getCache().has(Band.class, id))
            b = dataLayer.getCache().get(Band.class, id);
        else {
            try{
                this.qry_band.setInt(1, id);
                try(ResultSet rs = this.qry_band.executeQuery()){
                    if(rs.next()){
                        b = createBand(rs);
                        dataLayer.getCache().add(Band.class, b);
                    }
                }
            }catch (SQLException e){
                throw new DataException("Non riesco a caricare la band con id: " + id + " errore : " + e);
            }
        }
        /*
        return b;
        Band bi = null;
        int bi_id = -1;

        this.qry_band.setInt(1, id);

        try(ResultSet rs = this.qry_band.executeQuery()) {
            if (rs.next()) {
                bi = new BandImpl();
                bi_id = rs.getInt("id");
                bi.setNome_arte(rs.getString("nome"));
                bi.setGenere(Genere.getById(rs.getInt("gnome")));

                Cantante c =  new CantanteImpl();
                c.setNome(rs.getString("cnome"));
                c.setCognome(rs.getString("cognome"));
                c.setGenere(Genere.getById(rs.getInt("cgenere")));
                c.setNomearte(rs.getString("nomearte"));

                bi.setCantante(c);

            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        if (bi_id != -1) {
            this.qry_members.setInt(1, id);
            ArrayList<Musicista> a = null;

            try (ResultSet rs = this.qry_members.executeQuery()
            ) {
                if (rs.next()) {
                    a = new ArrayList<>();
                    do {
                        Musicista m = new MusicistaImpl();
                        m.setNome(rs.getString("nome"));
                        m.setCognome(rs.getString("cognome"));
                        m.setGenere(Genere.getById(rs.getInt("genere")));
                        m.setNomearte(rs.getString("nomearte"));
                        m.setRuolo(Ruolo.getById(rs.getInt("ruolo")));

                        a.add(m);

                    } while (rs.next());
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

            bi.setMusicista(a);

        }*/
        return b;
    }

    @Override
    public List<Band> getBands() {
        return null;
    }

    @Override
    public List<Band> getBands(String nome) throws DataException {
        List<Band> result = new ArrayList<>();
        try{
            gBandByNome.setString(1, nome);
            try(ResultSet rs = gBandByNome.executeQuery()){
                while(rs.next()){
                    result.add(getBand(rs.getInt("id")));
                }
            }
        }catch (SQLException e){throw new DataException("Non trovo band con questo nome");}
        return result;
    }
}
