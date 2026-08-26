package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.model.CType;
import com.tortuga.collectorsite.data.model.Collezione;
import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.result.TemplateResult;
import com.tortuga.framework.security.SecurityHelpers;
import com.tortuga.collectorsite.data.impl.CollezioneImpl;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

public class Profile extends CollectorSiteBaseController{

    protected void action_default(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException, IOException {
            TemplateResult result = new TemplateResult(getServletContext());
            request.setAttribute("referrer", request.getParameter("referrer"));
            request.setAttribute("error", "");

            if(SecurityHelpers.checkSession(request) == null)
                response.sendRedirect("home");
            else
            {
                List<Collezione> l = null;
                try {
                    HttpSession session = SecurityHelpers.checkSession(request);
                    if(session != null) {
                        int uid = (Integer) session.getAttribute("userid");
                        l = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO().getCollezioniByUser(uid);

                        Utente u = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getPersonaDAO().getUtenteById(uid);
                        request.setAttribute("utente", u);
                    }
                } catch (SQLException | DataException e) {
                    throw new RuntimeException(e);
                }

                if (l != null && !l.isEmpty()) {
                    Map<String, Map<String, Object>> map = new HashMap<>();

                    Iterator<Collezione> itr = l.iterator();

                    int iter = 0;
                    while (itr.hasNext()) {
                        Collezione curr = itr.next();

                        Map<String, Object> currmap = new HashMap<>();

                        currmap.put("key", curr.getKey());
                        currmap.put("nome", curr.getNome());
                        currmap.put("tipo", curr.getC_type().toString());
                        currmap.put("data", curr.getDate());

                        map.put("coll" + ++iter, currmap);
                    }
                    request.setAttribute("profilecoll", map);

                }
            }
        result.activate("profile.ftl.html", request, response);
    }

    protected void action_publicprofile(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException, IOException {
        try {
            TemplateResult result = new TemplateResult(getServletContext());
            request.setAttribute("referrer", request.getParameter("referrer"));
            request.setAttribute("error", "");
            request.setAttribute("id_utente", request.getParameter("id_utente"));

            Utente u = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getPersonaDAO().getUtenteById(Integer.parseInt(request.getParameter("id_utente")));
            request.setAttribute("utente", u);

            List<Collezione> l = null;
            try {
                    l = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO().getCollezioniPublicsByUser(u.getKey());
            } catch (SQLException | DataException e) {
                throw new RuntimeException(e);
            }

            if (l != null && !l.isEmpty()) {
                Map<String, Map<String, Object>> map = new HashMap<>();

                Iterator<Collezione> itr = l.iterator();

                int iter = 0;
                while (itr.hasNext()) {
                    Collezione curr = itr.next();

                    Map<String, Object> currmap = new HashMap<>();


                    currmap.put("key", curr.getKey());
                    currmap.put("nome", curr.getNome());
                    currmap.put("tipo", curr.getC_type().toString());
                    currmap.put("data", curr.getDate());


                    map.put("coll" + ++iter, currmap);
                }
                request.setAttribute("profilecoll", map);
            }


            result.activate("publicprofile.ftl.html", request, response);
        }catch (DataException e){}

    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, TemplateManagerException
    {
        try {
            HttpSession s = SecurityHelpers.checkSession(request);

            if(request.getParameter("id_utente")!= null){

                action_publicprofile(request, response);
            }else  if (s != null) {

                String https_redirect_url = SecurityHelpers.checkHttps(request);
                request.setAttribute("https-redirect", https_redirect_url);
                action_default(request, response);
            } else
                super.rediretToHome(request, response);

        } catch (TemplateManagerException | IOException ex) {
            handleError(ex, request, response);
        }
    }

}
