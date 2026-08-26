package com.tortuga.collectorsite.data.model;


import com.tortuga.framework.data.DataItem;

import java.util.ArrayList;

public interface Utente extends Persona{

    String getUsername();
    void setUsername(String username);

    String getPassword();
    void setPassword(String password);

    String getEmail();
    void setEmail(String email);

    String getPic();
    void setPic(String path);

}
