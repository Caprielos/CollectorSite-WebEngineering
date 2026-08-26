package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.impl.Utente_Disco;
import com.tortuga.collectorsite.data.model.Disco;
import com.tortuga.collectorsite.data.proxy.CollezioneProxy;
import com.tortuga.collectorsite.data.proxy.Utente_DiscoProxy;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.result.TemplateResult;
import com.tortuga.framework.security.SecurityHelpers;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DischiList extends CollectorSiteBaseController {

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException, TemplateManagerException, DataException, SQLException {
        TemplateResult res = new TemplateResult(getServletContext());

        int idcoll = Integer.parseInt(request.getParameter("id"));
        CollezioneProxy c = null;

        List<Utente_Disco> l = null;
        try {

            //aggiungo click
            ((CollectorSiteDataLayer)request.getAttribute("datalayer")).getCollezioneDAO().addClick(idcoll);
            l = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO().getUtenteDischiByColl(idcoll);
            c = (CollezioneProxy) ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO().getCollezione(idcoll);
        } catch (SQLException | DataException e) {
            throw new RuntimeException(e);
        }

        if (c != null) {
            request.setAttribute("coll", c.getNome());
            request.setAttribute("idcoll", c.getKey());
            request.setAttribute("idu", c.getUtente().getKey());
        }

        if (l != null && !l.isEmpty()) {
            Map<String, Map<String, Object>> map = new HashMap<>();

            Iterator<Utente_Disco> itr = l.iterator();

            int iter = 0;
            while (itr.hasNext()) {
                Utente_DiscoProxy curr = (Utente_DiscoProxy) itr.next();
                Disco d = curr.getDisco();

                Map<String, Object> currmap = new HashMap<>();

                currmap.put("id", d.getKey());
                currmap.put("idu", curr.getUtente().getKey());
                currmap.put("titolo", d.getTitolo());
                currmap.put("durata", d.getDurata());
                currmap.put("genere", d.getGenere().toString());
                currmap.put("copertina", d.getCopertina());
                currmap.put("anno", d.getAnno());
                currmap.put("barcode", d.getBarcode());
                currmap.put("retro", d.getRetro());
                currmap.put("libretto", d.getLibretto());
                currmap.put("casa", d.getCasaDiscografica().getNome());
                currmap.put("casalogo", d.getCasaDiscografica().getLogo());

                currmap.put("valore", curr.getValore());
                currmap.put("quantita", curr.getQuantita());
                currmap.put("commento", curr.getCommento());
                currmap.put("stato", curr.getStato().toString());

                map.put("disk" + ++iter, currmap);
            }

            request.setAttribute("disks", map);

        }

        HttpSession s = SecurityHelpers.checkSession(request);
        if (s != null){
            List<Utente_Disco> l1 = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO()
                    .getUtenteDischiByUId((int)s.getAttribute("userid"));

            if (l1 != null && !l1.isEmpty())
                request.setAttribute("fdisk", l1);

        }


        res.activate("dischiList.ftl.html", request, response);
    }

    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, TemplateManagerException {
        try {
            action_default(request, response);

        } catch (IOException | TemplateManagerException | DataException | SQLException ex) {
            handleError(ex, request, response);
        }

    }


}
