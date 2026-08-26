package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.impl.UtenteImpl;
import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.customexception.UsernameException;
import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.result.TemplateResult;
import com.tortuga.framework.security.SecurityHelpers;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

public class Register extends CollectorSiteBaseController{
    protected void action_default(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException {
        TemplateResult result = new TemplateResult(getServletContext());
        request.setAttribute("referrer", request.getParameter("referrer"));
        request.setAttribute("error", "");
        result.activate("register.ftl.html", request, response);
    }

    private void action_register(HttpServletRequest request, HttpServletResponse response) throws IOException{
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String nome = request.getParameter("nome");
        String cognome = request.getParameter("cognome");
        String email = request.getParameter("email");

            if(!username.isEmpty() && !password.isEmpty()  && !email.isEmpty()){
                try {
                    if(nome.isEmpty() && cognome.isEmpty()){
                        nome = "Non specificato";
                        cognome = "Non specificato";
                    }
                    Utente u = ((CollectorSiteDataLayer)request.getAttribute("datalayer")).getPersonaDAO().register(nome, cognome, username, password, email);
                    SecurityHelpers.createSession(request, u);
                    //vai alla home
                        response.sendRedirect("home");
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                } catch (UsernameException e) {
                    try {
                        TemplateResult result = new TemplateResult(getServletContext());
                        request.setAttribute("error", "Username già presente nel nostro database");
                        result.activate("register.ftl.html", request, response);
                    } catch (TemplateManagerException ex) {
                        throw new RuntimeException(ex);
                    }
                }

            }else {
                try {
                    TemplateResult result = new TemplateResult(getServletContext());
                    request.setAttribute("error", "Compila i campi necessari");
                    result.activate("register.ftl.html", request, response);
                } catch (TemplateManagerException ex) {
                    throw new RuntimeException(ex);
                }
            }
    }

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException
     */
    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, TemplateManagerException {
        try {
            if (request.getParameter("register") != null) {
                action_register(request, response);
            } else {
                String https_redirect_url = SecurityHelpers.checkHttps(request);
                request.setAttribute("https-redirect", https_redirect_url);
                action_default(request, response);
            }
        } catch (IOException | TemplateManagerException ex) {
            handleError(ex, request, response);
        }
    }

}
