package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.impl.Utente_Disco;
import com.tortuga.collectorsite.data.model.*;
import com.tortuga.collectorsite.data.proxy.TracciaProxy;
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
import java.util.*;

public class TracceList extends CollectorSiteBaseController{

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException, TemplateManagerException {
        TemplateResult res = new TemplateResult(getServletContext());


        int iddisk = Integer.parseInt(request.getParameter("id"));
        Disco d = null;

        List<Traccia> l = null;
        try {
            HttpSession session = SecurityHelpers.checkSession(request);
            if(session != null) {
                l = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO().getTracce(iddisk);
                d = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO().getDisco(iddisk);
            }
        } catch (DataException | SQLException e) {
            throw new RuntimeException(e);
        }

        if (d != null)
            request.setAttribute("diskname", d.getTitolo());

        if (l != null && !l.isEmpty()) {
            Map<String, Map<String, Object>> map = new TreeMap<>();


            Iterator<Traccia> itr = l.iterator();

            int iter = 0;
            while (itr.hasNext()) {
                TracciaProxy curr = (TracciaProxy) itr.next();

                curr.setTrackKey(curr.getKey());

                List<Musicista> lm = curr.getMusicisti();

                Map<String, Object> currmap = new TreeMap<>();

                currmap.put("pos", iter+1);
                currmap.put("titolo", curr.getTitolo());
                currmap.put("durata", curr.getDurata());
                currmap.put("genere", curr.getGenere());

                /*
                Map<String, Object> artMapInner = new TreeMap<>();
                for (Musicista m : lm) {
                    artMapInner.put("ruolo", m.getRuolo().toString());
                    artMapInner.put("nomearte", m.getNomearte());
                    artMapInner.put("nome", m.getNome());
                    artMapInner.put("cognome", m.getCognome());
                    artMapInner.put("genere", m.getGenere().toString());
                }
                */

                currmap.put("artist", lm);

                map.put("track" + ++iter, currmap);
            }

            request.setAttribute("tracks", map);

        }

        res.activate("tracceList.ftl.html", request, response);
    }


    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, TemplateManagerException {
        try {
            HttpSession s = SecurityHelpers.checkSession(request);
            if (s != null)
                action_default(request, response);
            else
                super.rediretToHome(request, response);

        } catch (IOException | TemplateManagerException ex) {
            handleError(ex, request, response);
        }
    }
}
