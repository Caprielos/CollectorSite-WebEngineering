package com.tortuga.collectorsite.data.proxy;

import com.tortuga.collectorsite.data.impl.UtenteImpl;
import com.tortuga.framework.data.DataItemProxy;
import com.tortuga.framework.data.DataLayer;

public class UtenteProxy extends UtenteImpl implements DataItemProxy {

    protected boolean modified;
    protected DataLayer dataLayer;

    public UtenteProxy(DataLayer d){
        this.dataLayer = d;
        this.modified = false;
    }

    @Override
    public String getPic() {
        return super.getPic();
    }

    @Override
    public void setPic(String path) {
        super.setPic(path);
        this.modified = true;
    }

    @Override
    public void setNome(String nome) {
        super.setNome(nome);
        this.modified = true;
    }

    @Override
    public void setCognome(String cognome) {
        super.setCognome(cognome);
        this.modified = true;
    }

    @Override
    public void setUsername(String username) {
        super.setUsername(username);
        this.modified = true;
    }

    @Override
    public void setPassword(String password) {
        super.setPassword(password);
        this.modified = true;
    }

    @Override
    public void setEmail(String email) {
        super.setEmail(email);
        this.modified = true;
    }

    @Override
    public boolean isModified() {
        return modified;
    }

    @Override
    public void setModified(boolean dirty) {
        this.modified = dirty;
    }
}
