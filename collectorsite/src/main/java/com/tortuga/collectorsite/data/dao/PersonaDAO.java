package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.impl.CantanteImpl;
import com.tortuga.collectorsite.data.model.Band;
import com.tortuga.collectorsite.data.model.Cantante;
import com.tortuga.collectorsite.data.model.Musicista;
import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.customexception.UsernameException;
import com.tortuga.framework.data.DataException;

import javax.security.auth.login.LoginException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface PersonaDAO {

    /* UTENTE DAO SECTION */
    Utente creaUtente() throws DataException;

    Utente login(String username, String password) throws SQLException, LoginException;

    public Utente register(String nome, String cognome, String username, String password, String email) throws SQLException, UsernameException;

    List<Utente> getUtenti();

    Utente getUtenteById(int id) throws DataException;


    Utente getUtenteByUname(String uname) throws DataException;
    List<Utente> getUtentiByUname(String uname) throws DataException;


    /* CANTANTE DAO SECTION */
    Cantante creaCantante();

    Cantante getCantante(int cantanteid) throws DataException;

    List<Cantante> getCantanti() throws DataException;

    List<Cantante> getCantanti(String nome) throws DataException;





    /* MISICISTA DAO SECTION */
    Musicista createMusicista();

    Musicista getMusicista(int id) throws DataException;

    List<Musicista> getMusicistiByNome(String nome) throws DataException;
    Musicista getMusicistaBand(int id, int r) throws DataException;

    List<Musicista> getMusicisti(int id) throws SQLException, DataException;

    List<Musicista> getMusicistiByTrack(int id) throws SQLException, DataException;


}
