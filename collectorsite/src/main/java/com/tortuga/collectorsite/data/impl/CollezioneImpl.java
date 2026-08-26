package com.tortuga.collectorsite.data.impl;

import com.tortuga.collectorsite.data.model.CType;
import com.tortuga.collectorsite.data.model.Collezione;
import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.data.DataItemImpl;

import java.util.ArrayList;
import java.util.Objects;

public class CollezioneImpl extends DataItemImpl<Integer> implements Collezione {
    private String nome;
    private CType c_type;
    private String date;
    private ArrayList<Utente_Disco> utenteDisco;
    private Utente proprietario;
    private ArrayList<Utente> utenteShared;
    private boolean shared;

    public CollezioneImpl()
    {
        this.c_type = CType.PRIVATE;
        this.utenteDisco = new ArrayList<>();
        this.shared = false;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public CType getC_type() {
        return c_type;
    }

    public void setC_type(CType c_type) {
        this.c_type = c_type;

        if (c_type == CType.PRIVATE) {
            this.utenteShared = new ArrayList<>();
        }
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public Utente getUtente() {
        return this.proprietario;
    }

    @Override
    public void setUtente(Utente utenteImpl) {
        this.proprietario = utenteImpl;
    }

    public ArrayList<Utente_Disco> getDisco() {
        return this.utenteDisco;
    }

    public void setDisco(ArrayList<Utente_Disco> utenteDisco) {
        this.utenteDisco = utenteDisco;
    }

    /**
     *
     * @return null if var 'shared' is false;
     */
    public ArrayList<Utente> getUtenteCondiviso() {
        if (this.shared)
            return this.utenteShared;

        return null;
    }

    public void setUtenteCondiviso(ArrayList<Utente> utenteImplCondiviso) {
        this.utenteShared = utenteImplCondiviso;
        this.shared = true;
    }

    @Override
    public void addUtenteCondiviso(Utente utente) {
        if (!this.utenteShared.contains(utente))
        {
            this.utenteShared.add(utente);
            this.shared = true;
        }
    }

    public boolean isShared()
    {
        return this.shared;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CollezioneImpl that = (CollezioneImpl) o;
        return c_type == that.c_type && shared == that.shared && nome.equals(that.nome) && date.equals(that.date) &&
                Objects.equals(utenteDisco, that.utenteDisco) && proprietario.equals(that.proprietario) &&
                Objects.equals(utenteShared, that.utenteShared);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, c_type, date, utenteDisco, proprietario, utenteShared, shared);
    }

    @Override
    public String toString() {
        return "CollezioneImpl{" +
                "nome='" + nome + '\'' +
                ", c_type=" + c_type +
                ", date='" + date + '\'' +
                ", utente=" + proprietario +
                ", shared=" + shared +
                '}';
    }
}
