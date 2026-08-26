package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.impl.Utente_Disco;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.result.TemplateResult;
import com.tortuga.framework.security.SecurityHelpers;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class CreateCollections extends CollectorSiteBaseController {

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException, DataException, SQLException {
        TemplateResult res = new TemplateResult(getServletContext());

        List<Utente_Disco> l = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO()
                .getUtenteDischiByUId((int)SecurityHelpers.checkSession(request).getAttribute("userid"));

        if (l != null && !l.isEmpty())
            request.setAttribute("fdisk", l);

        res.activate("createCollections.ftl.html", request, response);

    }


    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, TemplateManagerException {
        try {
            HttpSession s = SecurityHelpers.checkSession(request);
            if (s != null)
                action_default(request, response);
            else
                super.rediretToHome(request, response);

        } catch (IOException | TemplateManagerException | DataException | SQLException ex) {
            handleError(ex, request, response);
        }

    }


}
