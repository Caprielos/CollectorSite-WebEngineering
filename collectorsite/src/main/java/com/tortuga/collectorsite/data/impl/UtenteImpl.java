package com.tortuga.collectorsite.data.impl;

import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.data.DataItemImpl;

import java.util.Objects;

public class UtenteImpl  extends DataItemImpl<Integer> implements Utente {

    private String nome;
    private String cognome;
    private String username;
    private String password;
    private String email;

    private String pic;

    public UtenteImpl()
    {
        this.username = null;
        this.password = null;
        this.email = null;
    }
    @Override
    public String getNome() {
        return this.nome;
    }

    @Override
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String getCognome() {
        return this.cognome;
    }

    @Override
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String getPic() {
        return this.pic;
    }

    @Override
    public void setPic(String path) {
        this.pic = path;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UtenteImpl utente = (UtenteImpl) o;
        return username.equals(utente.username) && password.equals(utente.password) &&
                email.equals(utente.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, password, email);
    }

    @Override
    public String toString() {
        return "UtenteImpl{" +
                "name='" + nome + '\'' +
                ", surname='" + cognome + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
