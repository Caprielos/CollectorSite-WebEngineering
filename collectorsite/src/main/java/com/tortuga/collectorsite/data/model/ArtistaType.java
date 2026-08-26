package com.tortuga.collectorsite.data.model;

public enum ArtistaType {

    CANTANTE {
        @Override
        public String toString()
        {
            return "Cantante";
        }
    },
    MUSICISTA {
        @Override
        public String toString()
        {
            return "Musicista";
        }
    },
    BAND {
        @Override
        public String toString()
        {
            return "Band";
        }
    };

    public static ArtistaType getAType(String atype)
    {
        if (atype.equalsIgnoreCase(CANTANTE.toString()))
            return ArtistaType.CANTANTE;
        else if (atype.equalsIgnoreCase(MUSICISTA.toString()))
            return ArtistaType.MUSICISTA;
        else if (atype.equalsIgnoreCase(BAND.toString()))
            return ArtistaType.BAND;

        return null;
    }

    public static String getATypeString(String atype)
    {
        if (atype.equalsIgnoreCase(CANTANTE.toString()))
            return ArtistaType.CANTANTE.toString();
        else if (atype.equalsIgnoreCase(MUSICISTA.toString()))
            return ArtistaType.MUSICISTA.toString();
        else if (atype.equalsIgnoreCase(BAND.toString()))
            return ArtistaType.BAND.toString();

        return null;
    }

}
