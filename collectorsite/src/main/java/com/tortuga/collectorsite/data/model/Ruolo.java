package com.tortuga.collectorsite.data.model;

import java.util.ArrayList;
import java.util.List;

public enum Ruolo {
    CHITARRISTA{
        @Override
        public String toString() { return "Chitarrista"; }
    },
    CORO{
        @Override
        public String toString() { return "Coro"; }
    },
    BATTERIA{
        @Override
        public String toString() { return "Batteria"; }
    },
    BASSO{
        @Override
        public String toString() { return "Basso"; }
    },
    CANTANTE{
        @Override
        public String toString() { return "Cantante"; }
    };

    private static Ruolo[] list = Ruolo.values();

    public static Ruolo getById(int id){
        return list[(id -1)];
    }

    public static int listGetLastIndex() {
        return list.length;
    }

    public static int ruoloByName(String name){
        for(int i=0; i<list.length; i++){
            if(list[i].name().equalsIgnoreCase(name)) return i+1;
        }

        return -1;
    }

    public static List<String> toList()
    {
        List<String> l = new ArrayList<>();

        for (Ruolo r : list)
            l.add(r.toString());

        return l;
    }
}
