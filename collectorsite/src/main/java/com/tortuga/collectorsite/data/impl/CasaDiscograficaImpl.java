package com.tortuga.collectorsite.data.impl;

import com.tortuga.collectorsite.data.model.CasaDiscografica;
import com.tortuga.framework.data.DataItemImpl;

import java.util.Objects;

public class CasaDiscograficaImpl extends DataItemImpl<Integer> implements CasaDiscografica {

    private String nome;
    private String logo;

    public CasaDiscograficaImpl()
    {
        this.nome = null;
        this.logo = null;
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
    public String getLogo() {
        return this.logo;
    }

    @Override
    public void setLogo(String logo) {
        this.logo = logo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CasaDiscograficaImpl that = (CasaDiscograficaImpl) o;
        return nome.equals(that.nome) && logo.equals(that.logo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, logo);
    }

    @Override
    public String toString() {
        return "{" +
                "nome:'" + nome + '\'' +
                ", logo:'" + logo + '\'' +
                '}';
    }

    @Override
    public String toJson() {
        return "{" +
                "\"nome\":\"" + nome + '\"' +
                ", \"logo\":\"" + logo + '\"' +
                '}';
    }
}
