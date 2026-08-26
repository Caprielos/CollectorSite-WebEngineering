package com.tortuga.collectorsite.data.proxy;

import com.tortuga.collectorsite.data.impl.CasaDiscograficaImpl;
import com.tortuga.framework.data.DataItemProxy;
import com.tortuga.framework.data.DataLayer;

public class CasaDiscograficaProxy extends CasaDiscograficaImpl implements DataItemProxy {

    protected boolean modified;
    protected DataLayer dataLayer;

    public CasaDiscograficaProxy(DataLayer d)
    {
        this.dataLayer = d;
        this.modified = false;
    }

    @Override
    public void setNome(String nome) {
        super.setNome(nome);
        this.modified = true;
    }

    @Override
    public void setLogo(String logo) {
        super.setLogo(logo);
        this.modified = true;
    }

    @Override
    public void setKey(Integer key) {
        super.setKey(key);
        this.modified = true;
    }

    @Override
    public boolean isModified() {
        return this.modified;
    }

    @Override
    public void setModified(boolean dirty) {
        this.modified = dirty;
    }
}
