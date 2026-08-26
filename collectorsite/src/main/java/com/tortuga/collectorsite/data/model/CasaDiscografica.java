package com.tortuga.collectorsite.data.model;

import com.tortuga.framework.data.DataItem;

import java.util.ArrayList;

public interface CasaDiscografica extends DataItem<Integer>  {


    String getNome();

    void setNome(String nome);

    String getLogo();

    void setLogo(String logo);

    String toJson();

}
