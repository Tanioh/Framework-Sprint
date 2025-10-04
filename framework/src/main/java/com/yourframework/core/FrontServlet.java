package com.yourframework.core;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * FrontServlet - Servlet principal du framework MVC
 * Intercepte toutes les requêtes HTTP et affiche l'URL demandée
 */
public class FrontServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        processRequest(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        processRequest(request, response);
    }
    
    /**
     * Traite les requêtes HTTP et affiche l'URL demandée
     */
    private void processRequest(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Configuration de la réponse
        response.setContentType("text/html;charset=UTF-8");
        
        // Récupération de l'URL demandée
        String requestURI = request.getRequestURI();
        String contextPath = request.getContextPath();
        String servletPath = request.getServletPath();
        String pathInfo = request.getPathInfo();
        String queryString = request.getQueryString();
        
        // Génération de la réponse HTML
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Framework MVC - FrontServlet</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; margin: 40px; }");
            out.println("h1 { color: #333; }");
            out.println(".info { background-color: #f0f0f0; padding: 15px; border-radius: 5px; margin: 10px 0; }");
            out.println(".url { color: #0066cc; font-weight: bold; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>🚀 Framework MVC - Sprint 1</h1>");
            out.println("<h2>FrontServlet intercepte votre requête !</h2>");
            
            out.println("<div class='info'>");
            out.println("<h3>Informations de la requête :</h3>");
            out.println("<p><strong>URL complète :</strong> <span class='url'>" + requestURI + "</span></p>");
            out.println("<p><strong>Context Path :</strong> " + contextPath + "</p>");
            out.println("<p><strong>Servlet Path :</strong> " + servletPath + "</p>");
            out.println("<p><strong>Path Info :</strong> " + (pathInfo != null ? pathInfo : "null") + "</p>");
            out.println("<p><strong>Query String :</strong> " + (queryString != null ? queryString : "null") + "</p>");
            out.println("<p><strong>Méthode HTTP :</strong> " + request.getMethod() + "</p>");
            out.println("</div>");
            
            out.println("<div class='info'>");
            out.println("<h3>✅ Sprint 1 - Objectif atteint !</h3>");
            out.println("<p>Le FrontServlet intercepte avec succès toutes les requêtes vers <code>/ou/*</code></p>");
            out.println("<p>Peu importe l'URL que vous tapez, elle passe par ce servlet !</p>");
            out.println("</div>");
            
            out.println("</body>");
            out.println("</html>");
        }
        
        // Log de la requête dans la console du serveur
        System.out.println("FrontServlet - Requête interceptée : " + requestURI + 
                          " [" + request.getMethod() + "]");
    }
}