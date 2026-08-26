package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.model.Genere;
import com.tortuga.collectorsite.data.model.Ruolo;
import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.result.TemplateResult;
import com.tortuga.framework.security.SecurityHelpers;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class CreateDisco extends CollectorSiteBaseController {

    private void action_default(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException, TemplateManagerException {
        TemplateResult res = new TemplateResult(getServletContext());

        request.setAttribute("genere", Genere.toList());
        request.setAttribute("ruolo", Ruolo.toList());

        res.activate("createDisco.ftl.html", request, response);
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
