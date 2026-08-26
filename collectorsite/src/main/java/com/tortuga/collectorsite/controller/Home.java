package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.impl.UtenteImpl;
import com.tortuga.collectorsite.data.model.Band;
import com.tortuga.collectorsite.data.model.Collezione;
import com.tortuga.collectorsite.data.model.Utente;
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
import java.util.Map;

public class Home extends CollectorSiteBaseController{

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException, TemplateManagerException, SQLException, DataException {
        TemplateResult res = new TemplateResult(getServletContext());


        Map<Collezione, Utente> cp = null;
        Map<Collezione, Utente> cc = null;
        try {
            cp = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO().getFreshes(true);
            if(SecurityHelpers.checkSession(request) != null)
                cc = ((CollectorSiteDataLayer) request.getAttribute("datalayer"))
                        .getCollezioneDAO()
                        .getShared((int) request.getSession(false).getAttribute("userid"));
        } catch (SQLException | DataException e) {
            throw new RuntimeException(e);
        }

        System.out.println(cc);

        if (cp != null && !cp.isEmpty()) {
            Map<String, Map<String, Object>> map = new HashMap<>();

            int iter = 0;
            for (Map.Entry<Collezione, Utente> entry : cp.entrySet()) {
                Collezione curr = entry.getKey();
                Utente u = entry.getValue();

                Map<String, Object> currmap = new HashMap<>();

                currmap.put("id", curr.getKey());
                currmap.put("nomeu", u.getNome());
                currmap.put("uname", u.getUsername());
                currmap.put("cname", curr.getNome());
                currmap.put("data", curr.getDate());
                currmap.put("pic", u.getPic());

                map.put("coll" + ++iter, currmap);
            }

            request.setAttribute("freshes", map);
        }

        if (cc != null && !cc.isEmpty()) {
            Map<String, Map<String, Object>> map = new HashMap<>();

            int iter = 0;
            for (Map.Entry<Collezione, Utente> entry : cc.entrySet()) {
                Collezione curr = entry.getKey();
                Utente u = entry.getValue();

                Map<String, Object> currmap = new HashMap<>();

                currmap.put("id", curr.getKey());
                currmap.put("nomeu", u.getNome());
                currmap.put("uname", u.getUsername());
                currmap.put("cname", curr.getNome());
                currmap.put("data", curr.getDate());
                currmap.put("pic", u.getPic());

                map.put("coll" + ++iter, currmap);
            }

            request.setAttribute("shared", map);
        }

        res.activate("home.ftl.html", request, response);


    }
    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException {
        try {
            action_default(request, response);
        } catch (IOException | TemplateManagerException | SQLException ex) {
            handleError(ex, request, response);
        } catch (DataException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "CollectorSite home servlet";
    }// </editor-fold>
}
