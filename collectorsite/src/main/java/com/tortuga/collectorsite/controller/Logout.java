package com.tortuga.collectorsite.controller;

import com.tortuga.framework.result.TemplateManagerException;
import com.tortuga.framework.result.TemplateResult;
import com.tortuga.framework.security.SecurityHelpers;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class Logout extends CollectorSiteBaseController {
    @Override
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, TemplateManagerException
    {
        try {
            if (request.getParameter("logout") != null) {
                action_logout(request, response);
                response.sendRedirect("home");
            }
        } catch (IOException e) {
            handleError(e, request, response);
        }
    }

    private void action_logout(HttpServletRequest request, HttpServletResponse response) {
        SecurityHelpers.disposeSession(request);
    }
}
