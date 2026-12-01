package com.example;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {"/cart", "/checkout"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        // Check whether a session already exists
        HttpSession session = request.getSession(false);

        boolean loggedIn = session != null
                && session.getAttribute("user") != null;

        if (loggedIn) {
            // User is logged in, allow access
            chain.doFilter(req, resp);
        } else {
            // User is not logged in, redirect to login page
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
        }
    }
}
