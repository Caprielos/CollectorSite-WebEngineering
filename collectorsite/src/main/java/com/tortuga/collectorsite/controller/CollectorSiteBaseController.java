package com.tortuga.collectorsite.controller;



import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.framework.controller.AbstractBaseController;
import com.tortuga.framework.data.DataLayer;

import javax.servlet.ServletException;
import javax.sql.DataSource;
import java.sql.SQLException;

/**
 *
 * @author Kama
 */
public abstract class CollectorSiteBaseController extends AbstractBaseController {

    @Override
    protected DataLayer createDataLayer(DataSource ds) throws ServletException {
        try {
            return new CollectorSiteDataLayer(ds);
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }


}
