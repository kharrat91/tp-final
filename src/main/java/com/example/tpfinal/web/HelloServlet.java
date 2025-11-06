package com.example.tpfinal.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "helloServlet", urlPatterns = {"/hello"})
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><meta charset='UTF-8'><title>Hello</title></head><body>");
            out.println("<h2>Hello from Jakarta Servlet</h2>");
            out.println("<p>Le projet Maven WAR est prêt.</p>");
            out.println("<p><a href='" + req.getContextPath() + "/'>Retour à l'accueil</a></p>");
            out.println("</body></html>");
        }
    }
}

