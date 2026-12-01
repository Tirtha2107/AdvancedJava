package com.example;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/cart", "/checkout"})
public class ProtectedPageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        resp.getWriter().println("<h2>Protected Page</h2>");
        resp.getWriter().println("<p>You are logged in!</p>");
        resp.getWriter().println("<p>Page: "
                + req.getRequestURI() + "</p>");
    }
}
