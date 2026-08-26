package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.model.Collezione;
import com.tortuga.collectorsite.data.model.Disco;
import com.tortuga.collectorsite.data.model.Traccia;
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
import java.util.HashMap;
import java.util.List;

public class Statistiche extends CollectorSiteBaseController{

    protected void action_default(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException {
            TemplateResult result = new TemplateResult(getServletContext());

            HashMap<String ,Integer> artistiStat = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getArtistaHelperDAO().getClick();
            HashMap<String ,Integer> collezioniStat = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO().getClick();
            HttpSession s = SecurityHelpers.checkSession(request);

            HashMap<Collezione,Integer> myCollezioniStats = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO().getMyClick((int)s.getAttribute("userid"));

            if(artistiStat.isEmpty()) artistiStat = null;
            if (collezioniStat.isEmpty()) collezioniStat = null;
            if(myCollezioniStats.isEmpty()) myCollezioniStats = null;

            request.setAttribute("collezioni", collezioniStat);
            request.setAttribute("artisti", artistiStat);
            request.setAttribute("myColl", myCollezioniStats);
            result.activate("statistiche.ftl.html", request, response);
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, TemplateManagerException {
        HttpSession s = SecurityHelpers.checkSession(request);
        try{
            if (s != null) {
                action_default(request, response);
            } else{
                super.rediretToHome(request, response);
            }
        } catch (TemplateManagerException | IOException ex) {
            handleError(ex, request, response);
        }

    }
}
