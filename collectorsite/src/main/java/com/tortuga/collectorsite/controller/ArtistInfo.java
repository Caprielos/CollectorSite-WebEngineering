package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.model.Cantante;
import com.tortuga.collectorsite.data.model.Disco;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.result.TemplateResult;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class ArtistInfo extends CollectorSiteBaseController{

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException, DataException {
        try{
            TemplateResult result = new TemplateResult(getServletContext());
            String attribute = request.getParameter("id_artista");
            //aggiungo click
            int id = Integer.parseInt(attribute);
            ((CollectorSiteDataLayer)request.getAttribute("datalayer")).getArtistaHelperDAO().addClick(id);

            Object artista = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getArtistaHelperDAO().getArtista(id);
            request.setAttribute("artista", artista);

            ArrayList<Disco> dischi = new ArrayList<>();
            dischi = (ArrayList<Disco>) ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO().getDischiByArtista(id);
            request.setAttribute("dischi", dischi);

            result.activate("artistinfo.ftl.html", request, response);
        }catch (DataException | SQLException e){
            throw new DataException("Errore nel caricare info dell'artista");
        }
    }


    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, TemplateManagerException {
        try {
            action_default(request, response);
        }catch (IOException ex){
            handleError(ex, request, response);
        } catch (DataException e) {
            throw new RuntimeException(e);
        }
    }
}
