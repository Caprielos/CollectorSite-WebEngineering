package com.tortuga.collectorsite.data.model;


import com.tortuga.framework.data.DataItem;

import java.util.ArrayList;

 public interface Traccia extends DataItem<Integer> {

     String getTitolo();

     void setTitolo(String titolo);

     Double getDurata();

     String getDurataString();

     void setDurata(Double durata);

     Genere getGenere();

     void setGenere(Genere genere);

     ArrayList<Object> getArtisti();

     void setArtisti(ArrayList<Object> artisti);


      ArrayList<Musicista> getMusicisti();



      void setMusicisti(ArrayList<Musicista> musicisti);
 }
