package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.model.*;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.result.TemplateResult;
import com.tortuga.framework.security.SecurityHelpers;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SearchBar extends CollectorSiteBaseController {

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException, TemplateManagerException {
        try{
            String searchTerm = request.getParameter("key");
            TemplateResult res = new TemplateResult(getServletContext());


            //search collezioni
            ArrayList<Collezione> collezioni = (ArrayList<Collezione>) ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO().getCollezioniByNome(searchTerm);
            if(collezioni.isEmpty()) collezioni=null;
            //aggiungo collezioni condivise
            List<Collezione> collezioniCondivise = new ArrayList<>();
            if(SecurityHelpers.checkSession(request) != null){ //se quindi loggato
                //becco id utente
                int id_utente = (int)SecurityHelpers.checkSession(request).getAttribute("userid");
                collezioniCondivise = (ArrayList<Collezione>) ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO().getSharedByNome(searchTerm, id_utente);
                if(collezioniCondivise.isEmpty()) collezioniCondivise = null;
            }
            request.setAttribute("collezioni" ,collezioni);
            request.setAttribute("collezioniCondivise", collezioniCondivise);

            //search username
            ArrayList<Utente> utenti = (ArrayList<Utente>)((CollectorSiteDataLayer) request.getAttribute("datalayer")).getPersonaDAO().getUtentiByUname(searchTerm);

            if(utenti.isEmpty()) utenti = null;
            request.setAttribute("utenti", utenti);


            //Search dischi
            ArrayList<Disco> dischi = new ArrayList<>();
            dischi = (ArrayList<Disco>) ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO().getDischiByTitolo(searchTerm);
            if(dischi.isEmpty()) dischi = null;
            request.setAttribute("dischi", dischi);

            //Search Artisti
            ArrayList<Cantante> artisti = (ArrayList<Cantante>)((CollectorSiteDataLayer) request.getAttribute("datalayer")).getPersonaDAO().getCantanti(searchTerm);
            ArrayList<Band> band = (ArrayList<Band>)((CollectorSiteDataLayer) request.getAttribute("datalayer")).getBandDAO().getBands(searchTerm);
            ArrayList<Musicista> musicisti = (ArrayList<Musicista>)((CollectorSiteDataLayer) request.getAttribute("datalayer")).getPersonaDAO().getMusicistiByNome(searchTerm);
            System.out.println("Musicisti: " + musicisti.toString());
            ArrayList<Object> temp2 = new ArrayList<>();
//            add part
            if(artisti.isEmpty()) {
                artisti = null;
            } else{
                temp2.addAll(artisti);
            }
            if(band.isEmpty()){
                band = null;
            }else{
                temp2.addAll(band);
            }
            if(musicisti.isEmpty()){
                musicisti = null;
            }else{
                temp2.addAll(musicisti);
            }

            if(temp2.isEmpty()) temp2 = null;
            request.setAttribute("artisti", temp2);


            //Search Tracce
            List<Traccia> tracce = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getTracciaDAO().getTracce(searchTerm);
            if(tracce == null || tracce.isEmpty()) tracce = null;
            request.setAttribute("tracce", tracce);


            request.setAttribute("searchterm", searchTerm);
            res.activate("searchresult.ftl.html", request, response);

        }catch (DataException | SQLException ex) {
            handleError("Data access exception: " + ex.getMessage(), request, response);
        }

    }


    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, TemplateManagerException {
        try {
            action_default(request, response);
        }catch (IOException ex){
            handleError(ex, request, response);
        }
    }
}
