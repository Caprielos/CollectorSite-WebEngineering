package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.model.Collezione;
import com.tortuga.collectorsite.data.model.Disco;
import com.tortuga.collectorsite.data.model.Traccia;
import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.result.TemplateResult;
import com.tortuga.framework.security.SecurityHelpers;

import javax.security.auth.login.LoginException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DiscoInf extends CollectorSiteBaseController{


    protected void action_default(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException {
        try{
            TemplateResult result = new TemplateResult(getServletContext());
            System.out.println("Id disco: " +Integer.parseInt(request.getParameter("id_disco")) );
            Disco d = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO().getDisco(Integer.parseInt(request.getParameter("id_disco")));
            request.setAttribute("disco", d);
            List<Traccia> tracce = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO().getTracce(d.getKey());
            for(Traccia t : tracce){
                System.out.println("t.nome = " + t.getTitolo());
                System.out.println("t.getArtisti = " + t.getArtisti());
            }
            if(tracce.isEmpty()) tracce = null;
            request.setAttribute("tracce", tracce);
            result.activate("publicdisc.ftl.html", request, response);
        } catch (DataException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, TemplateManagerException {

            action_default(request, response);

    }

}
