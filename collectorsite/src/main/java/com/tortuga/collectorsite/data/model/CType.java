package com.tortuga.collectorsite.data.model;

public enum CType {
    PRIVATE {
        @Override
        public String toString()
        {
            return "Privata";
        }
    },
    PUBLIC {
        @Override
        public String toString()
        {
            return "Pubblica";
        }
    };

    public static String getCTypeString(boolean ctype)
    {
        return ctype ? PUBLIC.toString() : PRIVATE.toString();
    }

    public static CType getCType(boolean ctype)
    {
        return ctype ? PUBLIC : PRIVATE;
    }

    public static int getCTypeInt(CType c)
    {
        return c.toString().equalsIgnoreCase(CType.PUBLIC.toString()) ? 1 : 0;
    }

}