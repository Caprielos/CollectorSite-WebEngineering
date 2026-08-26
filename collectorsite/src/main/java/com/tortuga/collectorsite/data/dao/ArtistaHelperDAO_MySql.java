package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.model.Band;
import com.tortuga.collectorsite.data.model.Persona;
import com.tortuga.framework.data.DAO;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataLayer;

import javax.xml.crypto.Data;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ArtistaHelperDAO_MySql extends DAO implements ArtistaHelperDAO {

    private PreparedStatement getArtistaById;
    private PreparedStatement getFeats;
    private PreparedStatement aggiungiClick, controllaClick, createClick, getClick;


    public ArtistaHelperDAO_MySql(DataLayer d) {
        super(d);
        getArtistaById = null;
    }

    @Override
    public void init() throws DataException{
        try{
            super.init();
            getArtistaById = connection.prepareStatement("SELECT tipo FROM artista WHERE id = ?");
            getFeats = connection.prepareStatement("SELECT artista.id, artista.tipo FROM traccia JOIN feats ON feats.id_traccia = traccia.id JOIN artista ON artista.id = feats.id_artista WHERE traccia.id = ? ");
            controllaClick = connection.prepareStatement("SELECT * FROM artista_click WHERE id_artista = ?");
            aggiungiClick = connection.prepareStatement("UPDATE artista_click SET click = click+1 WHERE id_artista = ?");
            createClick = connection.prepareStatement("INSERT INTO `artista_click` (`id`, `id_artista`, `click`) VALUES (NULL, ?, '1') ");
            getClick = connection.prepareStatement("SELECT * FROM artista_click JOIN artista ON artista.id = artista_click.id_artista ORDER BY click DESC LIMIT 5");
        }catch (SQLException e){
            throw new DataException("Errore init datalayer", e);
        }
    }

    @Override
    public void destroy() throws DataException {
        super.destroy();
        try {
            this.getArtistaById.close();
            this.getFeats.close();
            this.controllaClick.close();
            this.aggiungiClick.close();
            this.createClick.close();
            this.getClick.close();

        } catch (SQLException ignored) {}

    }

    @Override
    public void addClick(int id_artista) {
        try{
            controllaClick.setInt(1, id_artista);
            try(ResultSet rs = controllaClick.executeQuery()){
                if(rs.next()){
                    System.out.println("Sono in add click nell'if");
                    aggiungiClick.setInt(1, id_artista);
                    aggiungiClick.executeUpdate();
                }else{
                    System.out.println("Sono in add click nell'else");
                    createClick.setInt(1, id_artista);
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
                    result.put(rs.getString("nomearte"), rs.getInt("click"));
                }
            }
        }catch (SQLException e){}

        return result;
    }

    @Override
    public Object getArtista(int id_artista) throws DataException {
        Object artista = null;

        //semplicemente prendo il tipo dell' artista e chiamo il dao che lo risolverà
        try{
            getArtistaById.setInt(1, id_artista);
            try(ResultSet rs = getArtistaById.executeQuery()){
                if(rs.next()){
                    switch (rs.getString("tipo")){
                        case "CANTANTE":
                            artista = (((PersonaDAO)dataLayer.getDAO(Persona.class)).getCantante(id_artista));
                            break;
                        case "MUSICISTA":
                            artista = (((PersonaDAO)dataLayer.getDAO(Persona.class)).getMusicista(id_artista));
                            break;
                        case "BAND":
                            artista = (((BandDAO)dataLayer.getDAO(Band.class)).getBand(id_artista));
                    }
                }

            }
        }catch (SQLException e){
            throw new DataException("Errore a getArtista", e);
        }
        return artista;
    }

    @Override
    public List<Object> getArtisti(int id_traccia) throws DataException {
        List<Object> feats = new ArrayList<>();
        System.out.println("Sono dentro get artisti");
        try{
            getFeats.setInt(1, id_traccia);
            try(ResultSet rs = getFeats.executeQuery()){
                while (rs.next()){
                    feats.add(getArtista(rs.getInt("id")));
                    System.out.println("Dentro get artisti id è: " +rs.getInt("id"));
                }
            }
        }catch (SQLException e){
            throw new DataException("Errore in getArtisti", e);
        }
        return feats;
    }
}
