package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.impl.CollezioneImpl;
import com.tortuga.collectorsite.data.model.*;
import com.tortuga.collectorsite.data.proxy.DiscoProxy;
import com.tortuga.framework.data.DataException;
import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.security.SecurityHelpers;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

public class AJAXHandler extends CollectorSiteBaseController{
    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, TemplateManagerException {
        try {
            String meth = request.getParameter("_type_");

            if(meth.equalsIgnoreCase("POST"))
                insert_into(request, response);
            else if (meth.equalsIgnoreCase("DELETE"))
                delete(request, response);
            else if (meth.equalsIgnoreCase("ADD")) {
                add_disco(request, response);
            } else if (meth.equalsIgnoreCase("DROP-DISK")) {
                drop_disco(request, response);
            } else if (meth.equalsIgnoreCase("NEW-DISK")) {
                new_disco(request, response);
            } else if (meth.equalsIgnoreCase("FETCH-DISK")) {
                fetch_disco(request, response);
            } else if (meth.equalsIgnoreCase("ADD-FEATS")) {
                add_feat(request, response);
            }

        } catch (TemplateManagerException | DataException | SQLException ex) {
            handleError(ex, request, response);
        }
    }

    private void add_feat(HttpServletRequest request, HttpServletResponse response) throws DataException, SQLException {
        String[] dati = request.getParameter("param").split(",");

        Map<String, Object> mdati = new TreeMap<>();

        mdati.put("nome", dati[0]);
        mdati.put("cognome", dati[1]);
        mdati.put("nomearte", dati[2]);
        mdati.put("genere", Genere.getByName(dati[3]));
        mdati.put("ruolo", Ruolo.ruoloByName(dati[4]));

        int id = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getBandDAO().storeBandArtista(mdati);

        try {
            response.getWriter().write(Integer.toString(id));
        } catch (IOException e){
            handleError(e, request, response);
        }


    }

    private void insert_into(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException, DataException, SQLException {
        boolean flag = false;
        Collezione c = new CollezioneImpl();
        c.setNome(request.getParameter("nome"));
        c.setC_type(CType.getCType(Boolean.parseBoolean(request.getParameter("tipo"))));

        HttpSession s = SecurityHelpers.checkSession(request);
        int idp = (int) s.getAttribute("userid");

        List<Integer> l = new ArrayList<>();
        List<String> ll = new ArrayList<>();
        String ids = request.getParameter("ids");

        if (ids != null){
            if (ids.indexOf(',') != -1)
                for (String a : ids.split(","))
                    l.add(Integer.parseInt(a));
            else {
                if(!ids.equalsIgnoreCase(""))
                    l.add(Integer.parseInt(ids));
            }

            flag = true;
        }

        String unames = request.getParameter("uname");
        if (unames != null && !unames.equals("")){
            if (unames.indexOf(',') != -1)
                Collections.addAll(ll, unames.split(","));
            else
                ll.add(unames);
        }

        if (flag)

            ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO()
                    .storeCollezione(c, idp, l, ll);


    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException, DataException, SQLException {
        int id = Integer.parseInt(request.getParameter("id"));

        ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO()
                .deleteCollezione(id);

        System.out.println("done");

    }

    public void add_disco(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException, DataException, SQLException {
        int idc = Integer.parseInt(request.getParameter("idc"));
        boolean flag = false;
        List<Integer> l = new ArrayList<>();
        String ids = request.getParameter("ids");

        if (ids != null){
            if (ids.indexOf(',') != -1)
                for (String a : ids.split(","))
                    l.add(Integer.parseInt(a));
            else
                l.add(Integer.parseInt(ids));

            flag = true;
        }

        if (flag)
            ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO()
                    .addDisk(idc, l);

    }


    private void drop_disco(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException, DataException, SQLException {
        int ids = Integer.parseInt(request.getParameter("ids"));
        int idc = Integer.parseInt(request.getParameter("idc"));

        ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO()
                .dropDiscoCollezione(ids, idc);

        System.out.println("done");

    }


    private void new_disco(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException, DataException, SQLException {
        String feats = request.getParameter("ft"); //0,1,2,3:1,2,3:2,4

        String preconfig = request.getParameter("preconfig");
        String[] step4_a = new String[0], step5_a = new String[0];

        String[] step1_a = request.getParameter("s1").split(",");
        String[] step2_a = request.getParameter("s2").split(",");
        String[] step3_a = request.getParameter("s3").split(",");

        if (preconfig.equals("false")) {
            step4_a = request.getParameter("s4").split(",");
            step5_a = request.getParameter("s5").split(",");
        }

        int idc = Integer.parseInt(request.getParameter("idc"));

        String[] feats_a;
        Map<Integer, List<Integer>> feats_map = new TreeMap<>();

        if (feats != null && !feats.equals("")){
            if (feats.indexOf(':') != -1) {
                feats_a = feats.split(":");
                for (String s : feats_a) {
                    String[] tmp = s.split(",");
                    List<Integer> tmp_list = new ArrayList<>();

                    for (int j = 1; j < tmp.length; j++)
                        tmp_list.add(Integer.parseInt(tmp[j]));

                    feats_map.put(Integer.parseInt(tmp[0]), tmp_list);
                }
            }
            else {
                feats_a = feats.split(",");
                List<Integer> tmp_list = new ArrayList<>();

                for (int j = 1; j < feats_a.length; j++)
                    tmp_list.add(Integer.parseInt(feats_a[j]));

                feats_map.put(Integer.parseInt(feats_a[0]), tmp_list);
            }
        }

        Map<String, Object> step1 = new TreeMap<>();
        step1.put("titolo", step1_a[0]);
        step1.put("durata", Double.parseDouble(step1_a[1]));
        step1.put("anno", step1_a[2]);
        step1.put("barcode", step1_a[3]);
        step1.put("genere", Genere.getByName(step1_a[4]));
        step1.put("copertina", step1_a[9].replaceAll("\\s+", ""));
        step1.put("retro", step1_a[10].replaceAll("\\s+", ""));
        step1.put("libretto", step1_a[11].replaceAll("\\s+", ""));

        Map<String, Object> step1_1 = new TreeMap<>();
        step1_1.put("copie", Integer.parseInt(step1_a[5]));
        step1_1.put("valore", Double.parseDouble(step1_a[6]));
        step1_1.put("commento", step1_a[7]);
        step1_1.put("stato", Stato.getByName(step1_a[8]));

        Map<String, Object> step2 = new TreeMap<>();
        step2.put("casadiscografica", step2_a[0]);
        step2.put("logo", step2_a[1].replaceAll("\\s+", ""));

        Map<String, Object> step3 = new TreeMap<>();
        step3.put("bandnome", step3_a[0]);
        step3.put("bandgenere", Genere.getByName(step3_a[1]));


        Map<String, Map<String, Object>> step4 = new TreeMap<>();
        for (int i = 0; i < (step4_a.length / 5); i++){
            Map<String, Object> innerStep4 = new TreeMap<>();
            innerStep4.put("nomearte", step4_a[(i*5)]);
            innerStep4.put("nome", step4_a[(i*5)+1]);
            innerStep4.put("cognome", step4_a[(i*5)+2]);
            innerStep4.put("genere", Genere.getByName(step4_a[(i*5)+3]));
            innerStep4.put("ruolo", Ruolo.ruoloByName(step4_a[(i*5)+4]));

            step4.put("artista_" + i, innerStep4);
        }


        Map<String, Map<String, Object>> step5 = new TreeMap<>();
        for (int i = 0; i < (step5_a.length / 3); i++){
            Map<String, Object> innerStep5 = new TreeMap<>();
            innerStep5.put("titolo", step5_a[(i*3)]);
            innerStep5.put("durata", Double.parseDouble(step5_a[(i*3)+1]));
            innerStep5.put("genere", Genere.getByName(step5_a[(i*3)+2]));

            step5.put("track_" + i, innerStep5);
        }


        /* CASA DISCOGRAFICA */
        int casad_id = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCasaDiscograficADAO().storeCasadiscografica(step2);

        /* BAND */
        Map<Integer, Boolean> band_map = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getBandDAO().storeBand(step3);
        Map<Integer, Integer> aritst_ks = new TreeMap<>();

        boolean band_check = false;
        int band_id = -1;

        for(Map.Entry<Integer, Boolean> check : band_map.entrySet()) {
            band_check = check.getValue();
            band_id = check.getKey();

            if (band_check){
                /* LIST ARTISTA */
                for (Map.Entry<String, Map<String, Object>> entry : step4.entrySet())
                    aritst_ks.put(((CollectorSiteDataLayer) request.getAttribute("datalayer")).getBandDAO().storeBandArtista(entry.getValue()), (Integer) entry.getValue().get("ruolo"));

                /* ASSOC BAND ARTISTI */
                ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getBandDAO().storeBandAssoc(band_id, aritst_ks);
            }
        }


        if (casad_id != -1) { // on success
            step1.put("casaid", casad_id);

            /* DISCO & ASSOC_DISCO_ARTISTA */
            step1.put("idband", band_id);
            int disk_id = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO().storeDisco(step1);

            if (disk_id != -1) {
                step1_1.put("userid", SecurityHelpers.checkSession(request).getAttribute("userid"));
                step1_1.put("diskid", disk_id);

                /* DISCO UTENTE */
                int udisk_id = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO().storeDiscoUtente(step1_1);

                int i = 0;
                for(Map.Entry<String, Map<String, Object>> entry : step5.entrySet()){
                    int id_track = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getTracciaDAO().storeTraccia(entry.getValue(), disk_id);

                    if (id_track != -1) {
                        if (feats_map.get(i) != null)
                            ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getTracciaDAO().storeFeat(id_track, feats_map.get(i));

                        List<Integer> l = new ArrayList<>(aritst_ks.keySet());
                        ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getTracciaDAO().storeTracciaMusicista(id_track, l);

                        i = i + 1;
                    }
                }

                if (udisk_id != -1) {
                    List<Integer> l = new ArrayList<>();
                    l.add(udisk_id);

                    /* ADD DISCO INTO COLLEZIONE */
                    ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getCollezioneDAO().addDisk(idc, l);
                }
            }
        }
    }


    private void fetch_disco(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException, DataException, SQLException {
        String disktitle = request.getParameter("param");

        List<Disco> l = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getDiscoDAO().getDischiByTitolo(disktitle);

        Iterator<Disco> itr = l.iterator();

        while (itr.hasNext()){
            DiscoProxy d = (DiscoProxy) itr.next();
            d.setCasaDiscografica(d.getCasaDiscografica());
            d.setArtist(d.getArtist());

            try {
                response.getWriter().write(d.toJson());
                response.getWriter().write('%');
            } catch (IOException e) {
                handleError(e, request, response);
            }
        }



    }


}
