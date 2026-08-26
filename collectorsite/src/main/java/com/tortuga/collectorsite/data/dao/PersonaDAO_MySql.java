package com.tortuga.collectorsite.data.dao;

import com.tortuga.collectorsite.data.impl.CantanteImpl;
import com.tortuga.collectorsite.data.impl.MusicistaImpl;
import com.tortuga.collectorsite.data.impl.UtenteImpl;
import com.tortuga.collectorsite.data.model.*;
import com.tortuga.collectorsite.data.proxy.*;
import com.tortuga.framework.customexception.UsernameException;
import com.tortuga.framework.data.DAO;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.data.DataLayer;

import javax.security.auth.login.LoginException;
import javax.swing.undo.CannotRedoException;
import javax.xml.crypto.Data;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO_MySql extends DAO implements PersonaDAO{

    /* QUERY UTENTE */
    private PreparedStatement qry_login;
    private PreparedStatement qry_register;
    private PreparedStatement qry_checkUsername;
    private PreparedStatement qry_all_users;

    private PreparedStatement qry_get_utente_by_id;
    private PreparedStatement qry_get_utente_by_uname;
    private PreparedStatement getUtentiByName;

    /* QUERY CANTANTE */
    private PreparedStatement qry_store_cantante;
    private PreparedStatement qry_cantante, cCantanteByNome;
    private PreparedStatement qry_c_band;
    private PreparedStatement qry_cantanti;



    /* QUERY MUSICISTA */
    private PreparedStatement qry_musicista, qry_musicista2, qry_musicista3;
    private PreparedStatement qry_store_musicista;
    private PreparedStatement gMusicistaByName;

    public PersonaDAO_MySql(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException{
        try {
            super.init();

            // PRE_COMP QRY UTENTE
            this.qry_login = connection.prepareStatement("SELECT * FROM utente WHERE username=? AND password=?");
            this.qry_register = connection.prepareStatement("INSERT INTO utente(nome, cognome, username, password, email, profile_pic) VALUES(?,?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS);
            this.qry_checkUsername = connection.prepareStatement("SELECT * FROM utente WHERE username = ?");
            this.qry_all_users = connection.prepareStatement("SELECT * FROM `utente` u ORDER BY u.id DESC LIMIT 10");
            this.qry_get_utente_by_id = connection.prepareStatement("SELECT * FROM utente WHERE id = ?");
            this.qry_get_utente_by_uname = connection.prepareStatement("SELECT * FROM utente u WHERE u.username = ?");
            getUtentiByName = connection.prepareStatement("SELECT * FROM utente WHERE username LIKE CONCAT('%',?,'%')");



            // PRE_COMP QRY CANTANTE
            this.qry_cantante = connection.prepareStatement("SELECT * FROM artista a WHERE a.id = ?");
            cCantanteByNome = connection.prepareStatement("SELECT * FROM `artista` WHERE nomearte LIKE CONCAT('%',?,'%') AND tipo = 'CANTANTE'");



            // PRE_COMP QRY MUSICISTA
            this.qry_musicista = connection.prepareStatement("SELECT * FROM artista a WHERE a.id = ?");
            this.qry_musicista2 = connection.prepareStatement("SELECT bm.ruolo, bm.id_musicista FROM band_musicista bm WHERE bm.id_band = ?");
            this.qry_musicista3 = connection.prepareStatement("SELECT DISTINCT bm.ruolo, bm.id_musicista FROM traccia_musicisti tm JOIN disco_traccia dt ON tm.id_traccia = dt.id_traccia JOIN disco_artista da ON  da.id_disco = dt.id_disco JOIN band_musicista bm ON da.id_artista = bm.id_band WHERE tm.id_traccia = ?");
            gMusicistaByName = connection.prepareStatement("SELECT * FROM `artista` WHERE nomearte LIKE CONCAT('%',?,'%') AND tipo = 'MUSICISTA'");
            this.qry_c_band = connection.prepareStatement
            (
        "SELECT m.nome, m.cognome, m.genere, m.nomearte, bm.ruolo FROM band_musicista bm " +
                "JOIN musicista m ON bm.id_musicista = m.id " +
                "WHERE bm.id_band = ?;"
            );

        } catch (SQLException e) {
            throw new DataException("Errore nell' inizializzare il data layer");
        }
    }

    @Override
    public void destroy() throws DataException{
        try{
            this.qry_login.close();
            this.qry_register.close();
            this.qry_checkUsername.close();
            this.qry_all_users.close();

            this.qry_get_utente_by_id.close();
            this.qry_get_utente_by_uname.close();
            this.getUtentiByName.close();

            this.qry_store_cantante.close();
            this.qry_cantante.close();
            this.cCantanteByNome.close();

            this.qry_c_band.close();
            this.qry_cantanti.close();

            this.qry_musicista.close();
            this.qry_musicista2.close();
            this.qry_musicista3.close();

            this.qry_store_musicista.close();

        }catch (SQLException e){}
        super.destroy();
    }



    /*
     *
     * UTENTE DAO MYSQL IMPL
     *
     */
    @Override
    public Utente creaUtente(){
        return new UtenteProxy(getDataLayer());
    }


    public Utente creaUtente(ResultSet rs) throws DataException {
        UtenteProxy u = (UtenteProxy) creaUtente();

        try{
            u.setKey(rs.getInt("id"));
            u.setNome(rs.getString("nome"));
            u.setCognome(rs.getString("cognome"));
            u.setUsername(rs.getString("username"));
            u.setEmail(rs.getString("email"));
            u.setPic(rs.getString("profile_pic"));
                // NON CONVIENE PRENDERE LA PASSWORD!!!!
        }catch (SQLException e){throw new DataException("Non trovo nessun utente", e);}

        return u;
    }

    @Override
    public Utente register(String nome, String cognome, String username, String password, String email) throws SQLException, UsernameException {
        UtenteProxy u = null;
        try{
            this.qry_checkUsername.setString(1, username);
            try(ResultSet rs = this.qry_checkUsername.executeQuery()){
                if(rs.next()){ //se uguale true significa che esiste l'username
                    throw new UsernameException();
                }
            }
        }catch (SQLException e){e.printStackTrace();}
        try{
            String ppic = PathUtils.getRandomProfilePic();

            this.qry_register.setString(1, nome);
            this.qry_register.setString(2, cognome);
            this.qry_register.setString(3, username);
            this.qry_register.setString(4, password);
            this.qry_register.setString(5, email);
            this.qry_register.setString(6, ppic);
            if(this.qry_register.executeUpdate() == 1){
                u = (UtenteProxy) creaUtente();
                ResultSet keys = qry_register.getGeneratedKeys();

                if (keys.next())
                {
                    u.setKey(keys.getInt(1));
                    u.setNome(nome);
                    u.setCognome(cognome);
                    u.setUsername(username);
                    u.setPassword(password);
                    u.setEmail(email);
                    u.setPic(ppic);
                }

            }
        }catch (SQLException e){e.printStackTrace();    throw new SQLException("Errore nella creazione utente");}
        return u;
    }

    @Override
    public Utente login(String username, String password) throws SQLException, LoginException {
        UtenteProxy u = null;
        try{
            this.qry_login.setString(1, username);
            this.qry_login.setString(2, password);
            try(ResultSet rs = this.qry_login.executeQuery()){
                if (rs.next()){
                    u = (UtenteProxy) creaUtente();
                    u.setKey(rs.getInt("id"));
                    u.setNome(rs.getString("nome"));
                    u.setCognome(rs.getString("cognome"));
                    u.setUsername(rs.getString("username"));
                    u.setPassword(rs.getString("password"));
                    u.setEmail(rs.getString("email"));
                }
            }
        }catch (SQLException e) {
            throw new SQLException("Errore login");
        }
        if (u == null)
            throw new LoginException("Errore");
        return u;
    }

    @Override
    public List<Utente> getUtenti() {
        ArrayList<Utente> a = null;

        try (ResultSet rs = this.qry_all_users.executeQuery()) {
            if (rs.next()) {
                a = new ArrayList<>();
                do {
                    Utente u = new UtenteImpl();

                    u.setKey(rs.getInt("id"));
                    u.setNome(rs.getString("nome"));
                    u.setCognome(rs.getString("cognome"));
                    u.setUsername(rs.getString("username"));
                    u.setPassword(rs.getString("password"));
                    u.setEmail(rs.getString("email"));

                    a.add(u);

                } while (rs.next());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return a;
    }

    @Override
    public Utente getUtenteById(int id) throws DataException {
        Utente u = null;
        if(dataLayer.getCache().has(Utente.class, id)){
            u = dataLayer.getCache().get(Utente.class, id);
        }else{
            try{
                qry_get_utente_by_id.setInt(1, id);
                    try(ResultSet rs = qry_get_utente_by_id.executeQuery()){
                        if(rs.next()) {
                            u = creaUtente(rs);
                            dataLayer.getCache().add(Utente.class, u);
                        }
                    }
            }catch (SQLException e){throw new DataException("Non trovo l'utente dall'id", e);}
        }
        return u;
    }

    @Override
    public Utente getUtenteByUname(String uname) throws DataException {
        Utente u = null;
        try{
            qry_get_utente_by_uname.setString(1, uname);
            try(ResultSet rs = qry_get_utente_by_uname.executeQuery()){
                System.out.println("prova: " + rs);
                if(rs.next()) {
                    u = creaUtente(rs);
                    dataLayer.getCache().add(Utente.class, u);
                }
            }
        }catch (SQLException e){
            throw new DataException("Non trovo l'utente dall'id", e);
        }

        return u;

    }

    @Override
    public List<Utente> getUtentiByUname(String uname) throws DataException{
        List<Utente> result = new ArrayList<>();
        try{
            getUtentiByName.setString(1, uname);
            try(ResultSet rs = getUtentiByName.executeQuery()){
                while(rs.next()) {
                    result.add(getUtenteById(rs.getInt("id")));
                }
            }
        }catch (SQLException e){
            throw new DataException("Non trovo l'utente dal nome", e);
        }

        return result;

    }










    /*
     *
     * END UTENTE DAO MYSQL IMPL
     *
     */















    @Override
    public Cantante creaCantante()
    {
        return new CantanteProxy(getDataLayer());
    }


    public Cantante creaCantante(ResultSet rs) throws DataException {
        try{
            CantanteProxy cp = (CantanteProxy) creaCantante();

            cp.setKey(rs.getInt("id"));
            cp.setNome(rs.getString("nome"));
            cp.setCognome(rs.getString("cognome"));
            cp.setGenere(Genere.getById(rs.getInt("genere")));
            cp.setNomearte(rs.getString("nomearte"));

            return cp;
        }catch (SQLException e){
            throw new DataException("Errore di crezione cantante in personaDaoMysql", e);
        }
    }

    @Override
    public Cantante getCantante(int cantanteid) throws DataException {
        Cantante c = null;

        if(dataLayer.getCache().has(Cantante.class, cantanteid))
            c = dataLayer.getCache().get(Cantante.class, cantanteid);
        else
            try {
                this.qry_cantante.setInt(1, cantanteid);

                try(ResultSet rs = this.qry_cantante.executeQuery()){
                    if(rs.next()){
                        c = creaCantante(rs);
                        dataLayer.getCache().add(Cantante.class, c);
                    }
                }
            }catch (SQLException e){throw new DataException("Non riesco a caricare il cantante con id: " + cantanteid + "errore : " + e);}

        return c;
    }

    @Override
    public List<Cantante> getCantanti() throws DataException {
        return null;
    }

    @Override
    public List<Cantante> getCantanti(String nome) throws DataException {
        List<Cantante> result = new ArrayList<>();
        try{
            cCantanteByNome.setString(1, nome);
            try(ResultSet rs = cCantanteByNome.executeQuery()){
                while(rs.next()){
                    result.add(getCantante(rs.getInt("id")));
                }
            }

        } catch (SQLException e) {
            throw new DataException("Non trovo cantanti per: " + nome);
        }


        return result;
    }



















    @Override
    public Musicista createMusicista() {
        return new MusicistaProxy(getDataLayer());
    }

    public Musicista creaMusicista(ResultSet rs) throws DataException {
        try{
            MusicistaProxy mp = (MusicistaProxy) createMusicista();

            mp.setKey(rs.getInt("id"));
            mp.setNome(rs.getString("nome"));
            mp.setCognome(rs.getString("cognome"));
            mp.setGenere(Genere.getById(rs.getInt("genere")));
            mp.setNomearte(rs.getString("nomearte"));

            return mp;
        }catch (SQLException e){
            throw new DataException("Errore di crezione miscista in personaDaoMysql", e);
        }
    }

    public Musicista creaMusicistaBand(ResultSet rs, int r) throws DataException {
        try{
            MusicistaProxy mp = (MusicistaProxy) createMusicista();

            mp.setKey(rs.getInt("id"));
            mp.setNome(rs.getString("nome"));
            mp.setCognome(rs.getString("cognome"));
            mp.setGenere(Genere.getById(rs.getInt("genere")));
            mp.setNomearte(rs.getString("nomearte"));
            mp.setRuolo(Ruolo.getById(r));

            return mp;
        }catch (SQLException e){
            throw new DataException("Errore di crezione miscista in personaDaoMysql", e);
        }
    }


    @Override
    public Musicista getMusicista(int id) throws DataException {
        Musicista m = null;

        if(dataLayer.getCache().has(Musicista.class, id))
            m = dataLayer.getCache().get(Musicista.class, id);
        else
            try {
                this.qry_musicista.setInt(1, id);

                try(ResultSet rs = this.qry_musicista.executeQuery()){
                    if(rs.next()){
                        m = creaMusicista(rs);
                        dataLayer.getCache().add(Musicista.class, m);
                    }
                }
            }catch (SQLException e) {
                throw new DataException("Non riesco a caricare il cantante con id: " + id + "errore : " + e);
            }

        return m;
    }

    @Override
    public List<Musicista> getMusicistiByNome(String nome) throws DataException {
        List<Musicista> result = new ArrayList<>();
        try{
            gMusicistaByName.setString(1, nome);
            try(ResultSet rs = gMusicistaByName.executeQuery()){
                while(rs.next()){
                    result.add(getMusicista(rs.getInt("id")));
                }
            }

        } catch (SQLException e) {
            throw new DataException("Non trovo cantanti per: " + nome);
        }
        return result;
    }

    @Override
    public Musicista getMusicistaBand(int id, int r) throws DataException {
        Musicista m = null;

        if(dataLayer.getCache().has(Musicista.class, id))
            m = dataLayer.getCache().get(Musicista.class, id);
        else
            try {
                this.qry_musicista.setInt(1, id);

                try(ResultSet rs = this.qry_musicista.executeQuery()){
                    if(rs.next()){
                        m = creaMusicistaBand(rs, r);
                        dataLayer.getCache().add(Musicista.class, m);
                    }
                }
            }catch (SQLException e) {
                throw new DataException("Non riesco a caricare il cantante con id: " + id + "errore : " + e);
            }
        return m;
    }



    @Override
    public List<Musicista> getMusicisti(int id) throws SQLException, DataException {
        List<Musicista> result = new ArrayList<>();

        this.qry_musicista2.setInt(1, id);

        try(ResultSet rs = this.qry_musicista2.executeQuery()){
            while(rs.next()){
                result.add(getMusicistaBand(rs.getInt("id_musicista"), rs.getInt("ruolo")));
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }

        return result;
    }

    @Override
    public List<Musicista> getMusicistiByTrack(int id) throws SQLException, DataException {
        List<Musicista> result = new ArrayList<>();
        this.qry_musicista3.setInt(1, id);

        try(ResultSet rs = this.qry_musicista3.executeQuery()){
            while(rs.next()){
                result.add(getMusicistaBand(rs.getInt("id_musicista"), rs.getInt("ruolo")));
            }
        }catch (SQLException | DataException e){
            throw new DataException("Non riesco a caricare le tracce", e);
        }

        return result;
    }
}
