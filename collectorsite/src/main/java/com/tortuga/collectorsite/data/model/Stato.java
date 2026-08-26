package com.tortuga.collectorsite.data.model;

public enum Stato {
    OTTIMO{
        @Override
        public String toString() { return "Ottimo"; }
    },
    BUONO{
        @Override
        public String toString() { return "Buono"; }
    },
    ACCETTABILE{
        @Override
        public String toString() { return "Accettabile"; }
    },
    ROVINATO{
        @Override
        public String toString() { return "Rovinato"; }
    };

    private static Stato[] list = Stato.values();

    public static Stato getById(int id){
        return list[(id)];
    }

    public static int listGetLastIndex() {
        return list.length;
    }

    public static int getByName(String nome){
        for(int i=0; i<list.length; i++){
            if(list[i].name().equalsIgnoreCase(nome)) return i;
        }
        return 0;
    }
}
