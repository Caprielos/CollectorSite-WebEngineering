package com.tortuga.collectorsite.controller;

import com.tortuga.collectorsite.data.dao.CollectorSiteDataLayer;
import com.tortuga.collectorsite.data.impl.UtenteImpl;
import com.tortuga.collectorsite.data.model.Utente;
import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.result.TemplateResult;
import com.tortuga.framework.security.SecurityHelpers;

import javax.security.auth.login.LoginException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

public class Login extends CollectorSiteBaseController{
    String referrer ="";
    protected void action_default(HttpServletRequest request, HttpServletResponse response) throws TemplateManagerException {
        TemplateResult result = new TemplateResult(getServletContext());
        request.setAttribute("referrer", request.getParameter("referrer"));
        referrer=request.getParameter("referrer");
        request.setAttribute("error", "");
        result.activate("login.ftl.html", request, response);
    }

    private void action_login(HttpServletRequest request, HttpServletResponse response) throws IOException, TemplateManagerException{
        String username = request.getParameter("username");
        String password = request.getParameter("password");

            if(!username.isEmpty() && !password.isEmpty()){

                try {
                    Utente u = ((CollectorSiteDataLayer) request.getAttribute("datalayer")).getPersonaDAO().login(username, password);
                    SecurityHelpers.createSession(request, u);

                    if(request.getParameter("referrer") != null)
                        response.sendRedirect(request.getParameter("referrer"));
                    else
                        response.sendRedirect("home");
                } catch (LoginException e) {
                    TemplateResult result = new TemplateResult(getServletContext());
                    request.setAttribute("referrer", referrer);
                    request.setAttribute("error", "Username e/o password sbagliati");
                    result.activate("login.ftl.html", request, response);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }else {
                handleError("Login andato male", request, response);
            }
    }

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws javax.servlet.ServletException
     */
    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, TemplateManagerException {
        try {
            if (request.getParameter("login") != null) {
                action_login(request, response);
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
