package com.bookstore.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class HeaderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        String storeName = getServletContext()
                .getInitParameter("storeName");

        HttpSession session = req.getSession(false);

        String user = session != null
                ? (String) session.getAttribute("user")
                : "Guest";

        AtomicInteger activeUsers = (AtomicInteger)
                getServletContext().getAttribute("activeUsers");

        int count = activeUsers.get();

        String context = req.getContextPath();

        var out = resp.getWriter();

        out.println("<header style='background:#263238;color:white;"
                + "padding:18px;display:flex;justify-content:space-between;"
                + "align-items:center;font-family:Arial;'>");

        out.println("<h2>" + storeName + "</h2>");

        out.println("<div>");
        out.println("Welcome, " + user + " &nbsp; | &nbsp;");

        if (session != null && session.getAttribute("user") != null) {

            out.println("<a style='color:white' href='"
                    + resp.encodeURL(context + "/catalog")
                    + "'>Home</a> &nbsp;");

            out.println("<a style='color:white' href='"
                    + resp.encodeURL(context + "/cart")
                    + "'>My Cart</a> &nbsp;");

            out.println("<a style='color:white' href='"
                    + resp.encodeURL(context + "/logout")
                    + "'>Logout</a>");
        } else {

            out.println("<a style='color:white' href='"
                    + resp.encodeURL(context + "/login.html")
                    + "'>Login</a>");
        }

        out.println("</div>");
        out.println("</header>");

        out.println("<p style='text-align:right;color:gray;"
                + "font-family:Arial;'>Active Users: " + count + "</p>");
    }
}
