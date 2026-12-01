package com.example;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/visit")
public class VisitServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Get the current session
        HttpSession session = req.getSession();

        // Get the previous visit count
        Integer count = (Integer) session.getAttribute("count");

        // Increase the count
        count = (count == null) ? 1 : count + 1;

        // Save the updated count in the session
        session.setAttribute("count", count);

        // Display the result
        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().println("<h2>You have visited " + count
                + " times in this session</h2>");
    }
}
