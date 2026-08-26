package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.model.Collezione;
import com.tortuga.collectorsite.data.proxy.CollezioneProxy;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class CollectionsList extends CollectorSiteBaseController{

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException, TemplateManagerException {
        TemplateResult res = new TemplateResult(getServletContext());

        List<Collezione> l = null;
        try {
            HttpSession session = SecurityHelpers.checkSession(request);
            if(session != null) {
                int uid = (Integer) session.getAttribute("userid");
                l = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO().getCollezioniByUser(uid);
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

                currmap.put("id", curr.getKey());
                currmap.put("nome", curr.getNome());
                currmap.put("tipo", curr.getC_type().toString());
                currmap.put("data", curr.getDate());
                currmap.put("count", curr.getDisco().size());

                map.put("coll" + ++iter, currmap);
            }
            request.setAttribute("profilecoll", map);
        }

        res.activate("collections.ftl.html", request, response);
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
