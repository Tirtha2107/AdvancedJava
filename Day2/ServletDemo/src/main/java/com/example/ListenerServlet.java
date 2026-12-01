package com.example;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/listener")
public class ListenerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        // Create or get the current session
        HttpSession session = req.getSession();

        Object start = getServletContext()
                .getAttribute("appStarted");

        Object users = getServletContext()
                .getAttribute("activeUsers");

        resp.setContentType("text/html;charset=UTF-8");

        resp.getWriter().println("<h2>Servlet Listener Example</h2>");
        resp.getWriter().println("<p>Application Started: "
                + start + "</p>");
        resp.getWriter().println("<p>Active Users: "
                + (users == null ? 0 : users) + "</p>");
        resp.getWriter().println("<p>Session ID: "
                + session.getId() + "</p>");
    }
}
