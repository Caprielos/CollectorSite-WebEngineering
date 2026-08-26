
package com.tortuga.collectorsite.data.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public enum Genere {
    ROCK {
        @Override
        public String toString() { return "Rock"; }
    },
    METAL{
        @Override
        public String toString() { return "Metal"; }
    },
    RAP{
        @Override
        public String toString() { return "Rap"; }
    },
    HIPHOP{
        @Override
        public String toString() { return "HipHop"; }
    },
    DANCE{
        @Override
        public String toString() { return "Dance"; }
    },
    ELETTRONICA{
        @Override
        public String toString() { return "Elettronica"; }
    },
    POP{
        @Override
        public String toString() { return "Pop"; }
    },
    RnB{
        @Override
        public String toString() { return "RnB"; }
    },
    JAZZ{
        @Override
        public String toString() { return "Jazz"; }
    },
    SOUL{
        @Override
        public String toString() { return "Soul"; }
    },
    DRUMnBASS{
        @Override
        public String toString() { return "Drumm and Bass"; }
    };

    private static Genere[] list = Genere.values();
    public static Genere getById(int id){
        return list[id - 1];
    }

    public static int getByName(String nome){
        for(int i=0; i<list.length; i++){
            if(list[i].name().equalsIgnoreCase(nome)) return i+1;
        }
        return 0;
    }

    public static int listGetLastIndex() {
        return list.length;
    }

    public static List<String> toList()
    {
        List<String> l = new ArrayList<>();

        for (Genere g : list)
            l.add(g.toString());

        return l;
    }
}