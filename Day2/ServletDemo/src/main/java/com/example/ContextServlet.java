
package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

@WebServlet("/context")
public class ContextServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        ServletContext ctx = getServletContext();

        // Get application-wide parameter
        String app = ctx.getInitParameter("appName");

        out.println("<h2>ServletContext Example</h2>");

        out.println("<p>Application: " + app + "</p>");

        out.println("<p>Server: " +
                    ctx.getServerInfo() + "</p>");

        out.println("<p>Real path: " +
                    ctx.getRealPath("/") + "</p>");

        // Write message to server log
        ctx.log("ContextServlet was called");
    }
}
