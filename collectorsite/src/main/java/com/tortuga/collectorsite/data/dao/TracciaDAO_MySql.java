package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.model.*;
import com.tortuga.collectorsite.data.proxy.CantanteProxy;
import com.tortuga.collectorsite.data.proxy.MusicistaProxy;
import com.tortuga.collectorsite.data.proxy.TracciaProxy;
import com.tortuga.framework.data.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TracciaDAO_MySql extends DAO implements TracciaDAO {
    private PreparedStatement iTraccia, gTracciaById, sTracc, iTraccia_autori, iTraccia_musicisti, gTracceByNome;

    private PreparedStatement qry_musicista, store_assoc_disco_track, store_track, store_assoc_track_art, check_track, store_feats;
    public TracciaDAO_MySql(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException{
        try{
            super.init();
            //precompilo query
            this.iTraccia = connection.prepareStatement("INSERT INTO traccia (titolo, durata, genere) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);

            this.iTraccia_autori = connection.prepareStatement("INSERT INTO feats (id_band, id_cantante, id_musicista, id_traccia) VALUES (?, ?, ?, ?)");

            this.iTraccia_musicisti = connection.prepareStatement("INSERT INTO traccia_musicisti (id_musicista, id_traccia) VALUES (?, ?)");

            this.qry_musicista = connection.prepareStatement("SELECT * FROM artista a WHERE a.id = ?");

            this.gTracciaById = connection.prepareStatement("SELECT * FROM traccia WHERE id = ?");

            this.sTracc = connection.prepareStatement("SELECT id FROM traccia");

            gTracceByNome = connection.prepareStatement("SELECT * FROM `traccia` WHERE titolo LIKE CONCAT('%',?,'%')");


            this.store_track = connection.prepareStatement("INSERT INTO `traccia` (`id`, `titolo`, `durata`, `genere`) " +
                    "VALUES (NULL, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS);


            this.store_assoc_disco_track = connection.prepareStatement("INSERT INTO `disco_traccia` (`id`, `id_disco`, `id_traccia`) " +
                    "VALUES (NULL, ?, ?);");

            this.store_assoc_track_art = connection.prepareStatement("INSERT INTO `traccia_musicisti` (`id`, `id_musicista`, `id_traccia`) " +
                    "VALUES (NULL, ?, ?);");

            this.check_track = connection.prepareStatement("SELECT * FROM traccia t WHERE t.titolo = ? ");

            this.store_feats = connection.prepareStatement("INSERT INTO feats (`id`, `id_traccia`, `id_artista`) VALUES (NULL, ?, ?)");

        }catch (SQLException e){
            throw new DataException("Error in init TracciaDaoMySql");
        }
    }

    @Override
    public Traccia createTraccia() {
        return new TracciaProxy(getDataLayer());
    }


    private TracciaProxy createTraccia(ResultSet rs) throws DataException{
        try{
            TracciaProxy t = (TracciaProxy) createTraccia();
            t.setKey(rs.getInt("id"));
            t.setTitolo(rs.getString("titolo"));
            t.setDurata(rs.getDouble("durata"));
            t.setTrackKey(t.getKey());
            t.setGenere(Genere.getById(rs.getInt("genere")));
                //RICORDA, i get dei vari list li prendi dal proxy
            return t;
        }catch (SQLException e){
            throw new DataException("Errore di crezione traccia in tracciaDaoMysql", e);
        }
    }

    @Override
    public Traccia getTraccia(int id) throws DataException {
        Traccia t = null;
        //vediamo se oggetto è già caricato
        if(dataLayer.getCache().has(Traccia.class, id)){
            t = dataLayer.getCache().get(Traccia.class, id);
        } else {
            //carichiamo nel database
            try{
                gTracciaById.setInt(1, id);
                try(ResultSet rs = gTracciaById.executeQuery()){
                    if(rs.next()){
                        t = createTraccia(rs);
                        //mettiamo nella cache
                        dataLayer.getCache().add(Traccia.class, t);
                    }
                }
            }catch (SQLException e){throw new DataException("Non riesco a caricare la traccia con id: " + id + "errore : " + e);}
        }
        return t;
    }

    @Override
    public List<Traccia> getTracce() throws DataException {
        List<Traccia> result = new ArrayList<>();
        try(ResultSet rs = sTracc.executeQuery()){
            while(rs.next()){
                result.add(getTraccia(rs.getInt("id")));  //non ottimizzato ma più semplice
            }
        }catch (SQLException e){throw new DataException("Non riesco a caricare le tracce", e);}

        return result;
    }

    @Override
    public List<Traccia> getTracce(String nome) throws DataException {
        List<Traccia> result = new ArrayList<>();
        try{
            gTracceByNome.setString(1, nome);
            try(ResultSet rs = gTracceByNome.executeQuery()){
                while(rs.next()){
                    result.add(getTraccia(rs.getInt("id")));  //non ottimizzato ma più semplice
                }
            }
        }catch (SQLException e){throw new DataException("Non riesco a caricare le tracce con titolo " + nome);}

        return result;
    }

    @Override
    public void storeTraccia(Traccia traccia) throws DataException {
        try{
            if (!(traccia.getKey() != null && traccia.getKey() > 0)){
                iTraccia.setString(1, traccia.getTitolo());
                iTraccia.setDouble(2, traccia.getDurata());
                iTraccia.setInt(3, Genere.getByName(traccia.getGenere().toString()));

                for(Object o : traccia.getArtisti()){
                    if(o instanceof Musicista){
                        iTraccia_autori.setInt(3, ((Musicista) o).getKey());
                    } else if (o instanceof Cantante) {
                        iTraccia_autori.setInt(2, ((Cantante) o).getKey());
                    }else {
                        iTraccia_autori.setInt(1, ((Band) o).getKey());
                    }

                    iTraccia_autori.setInt(4, traccia.getKey());

                    iTraccia_autori.execute();
                }

                for(Musicista m : traccia.getMusicisti()){
                    iTraccia_musicisti.setInt(1, m.getKey());
                    iTraccia_musicisti.setInt(2, traccia.getKey());
                    iTraccia_musicisti.execute();
                }

                if (iTraccia.executeUpdate() == 1)
                    try(ResultSet rs = iTraccia.getGeneratedKeys())
                    {
                        if (rs.next())
                        {
                            int id = rs.getInt(1);
                            traccia.setKey(id);
                            dataLayer.getCache().add(Traccia.class, traccia);
                        }
                    }

                if (traccia instanceof DataItemProxy)
                    ((DataItemProxy) traccia).setModified(false);
            }
        } catch (SQLException ex) {
            throw new DataException("Non riesco a salvare la nuova traccia", ex);
        }
    }


    public int storeTraccia(Map<String, Object> m, int iddisk) throws DataException, SQLException {
        this.store_track.setString(1, (String) m.get("titolo"));
        this.store_track.setDouble(2, (Double) m.get("durata"));
        this.store_track.setInt(3, (Integer) m.get("genere"));

        if (this.store_track.executeUpdate() == 1)
            try (ResultSet rs1 = this.store_track.getGeneratedKeys()) {
                if (rs1.next()) {
                    int id = rs1.getInt(1);
                    this.store_assoc_disco_track.setInt(1, iddisk);
                    this.store_assoc_disco_track.setInt(2, id);
                    this.store_assoc_disco_track.executeUpdate();

                    return id;
                }

            }

        return -1;
    }

    public void storeTracciaMusicista(int idtrack, List<Integer> ida) throws DataException, SQLException {
        for (int i : ida)
        {
            this.store_assoc_track_art.setInt(1, i);
            this.store_assoc_track_art.setInt(2, idtrack);
            this.store_assoc_track_art.executeUpdate();
        }
    }

    @Override
    public void storeFeat(int idtrack, List<Integer> idf) throws DataException, SQLException {
        for (Integer id : idf)
        {
            this.store_feats.setInt(1, idtrack);
            this.store_feats.setInt(2, id);
            this.store_feats.executeQuery();
        }
    }

    @Override
    public void destroy() throws DataException {
        super.destroy();
        try {
            this.iTraccia.close();
            this.gTracciaById.close();
            this.sTracc.close();
            this.iTraccia_autori.close();
            this.iTraccia_musicisti.close();
            this.gTracceByNome.close();

            this.qry_musicista.close();
            this.store_assoc_disco_track.close();
            this.store_track.close();
            this.store_assoc_track_art.close();
            this.check_track.close();
            this.store_feats.close();

        } catch (SQLException ignored) {}

    }
}
