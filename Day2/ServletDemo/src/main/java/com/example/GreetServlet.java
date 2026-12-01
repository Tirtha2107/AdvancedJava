
package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(
    urlPatterns = "/greet",
    initParams = {
        @WebInitParam(name = "greeting", value = "Welcome")
    },
    loadOnStartup = 1
)
public class GreetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");

        String greeting =
            getServletConfig().getInitParameter("greeting");

        PrintWriter out = resp.getWriter();

        out.println("<h2>" + greeting + " to Java Servlets!</h2>");
    }
}
