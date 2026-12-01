
package com.bookstore.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if ("student".equals(user) && "java123".equals(pass)) {

            HttpSession session = req.getSession();

            session.setAttribute("user", user);

            session.setAttribute(
                "cart",
                new java.util.LinkedHashMap<Integer, Integer>()
            );

            String cookiePath = req.getContextPath();

            if (req.getParameter("remember") != null) {

                Cookie cookie = new Cookie("savedUser", user);

                cookie.setMaxAge(7 * 24 * 60 * 60);
                cookie.setPath(cookiePath);

                resp.addCookie(cookie);

            } else {

                Cookie cookie = new Cookie("savedUser", "");

                cookie.setMaxAge(0);
                cookie.setPath(cookiePath);

                resp.addCookie(cookie);
            }

            resp.sendRedirect(
                resp.encodeRedirectURL(
                    req.getContextPath() + "/catalog"
                )
            );

        } else {

            resp.sendRedirect(
                resp.encodeRedirectURL(
                    req.getContextPath() + "/login.html?error=1"
                )
            );
        }
    }
}
