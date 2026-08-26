/*
 * ATTENZIONE: il codice di questa classe dipende dalla corretta definizione delle
 * risorse presente nei file context.xml (Resource) e web.xml (resource-ref).
 * Si veda la servlet principale per informazioni sulla configurazione del database
 *
 * WARNING: this class needs the definition of an external data source to work correctly.
 * See the Resource element in context.xml and the resource-ref element in web.xml
 * See the application main servlet for information of the database configuration
 *
 */
package com.tortuga.collectorsite.controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.*;
import java.nio.file.Files;

/**
 *
 * @author Giuseppe Della Penna
 */
public class UploadServlet extends HttpServlet {

    private File getUploadDirectory() throws IOException {
        String uploadPath = getServletContext().getRealPath("/uploads");
        if (uploadPath == null) {
            throw new IOException("La directory degli upload non è disponibile");
        }

        File uploadDirectory = new File(uploadPath);
        if (!uploadDirectory.exists() && !uploadDirectory.mkdirs()) {
            throw new IOException("Impossibile creare la directory degli upload");
        }
        return uploadDirectory;
    }

    private void action_upload(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        Part file_to_upload = request.getPart("filetoupload");
        if (file_to_upload == null || file_to_upload.getSubmittedFileName() == null
                || file_to_upload.getSubmittedFileName().isEmpty()) {
            throw new IOException("Nessun file selezionato");
        }

        File uploaded_file = File.createTempFile(
                "upload_",
                file_to_upload.getSubmittedFileName(),
                getUploadDirectory()
        );

        try (InputStream is = file_to_upload.getInputStream();
                OutputStream os = Files.newOutputStream(uploaded_file.toPath())) {
            byte[] buffer = new byte[1024];
            int read;
            while ((read = is.read(buffer)) > 0) {
                os.write(buffer, 0, read);
            }

            response.getWriter().print(uploaded_file.getName());
        }
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            if (request.getPart("filetoupload") != null) {
                action_upload(request, response);
            } else {
                response.getWriter().println("error");
            }
        } catch (IOException | ServletException ex) {
            response.getWriter().print("error");
        }
    }
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
}
