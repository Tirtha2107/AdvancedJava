
package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        // Get ServletConfig parameter
        String greeting =
            getServletConfig().getInitParameter("greeting");

        // Get ServletContext parameter
        ServletContext ctx = getServletContext();

        String appName = ctx.getInitParameter("appName");

        out.println("<h2>" + greeting + "!</h2>");
        out.println("<p>Application: " + appName + "</p>");
        out.println("<p>Welcome to Servlet Configuration</p>");
    }
}
