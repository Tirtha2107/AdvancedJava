package com.example;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.*;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class AppListener implements ServletContextListener,
        HttpSessionListener {

    private static final AtomicInteger activeUsers =
            new AtomicInteger();

    // Runs when the application starts
    @Override
    public void contextInitialized(ServletContextEvent e) {

        e.getServletContext().setAttribute("appStarted", new Date());

        System.out.println("Application started");
    }

    // Runs when the application stops
    @Override
    public void contextDestroyed(ServletContextEvent e) {

        System.out.println("Application stopped");
    }

    // Runs when a new session is created
    @Override
    public void sessionCreated(HttpSessionEvent e) {

        int n = activeUsers.incrementAndGet();

        e.getSession().getServletContext()
                .setAttribute("activeUsers", n);

        System.out.println("Active users: " + n);
    }

    // Runs when a session is destroyed
    @Override
    public void sessionDestroyed(HttpSessionEvent e) {

        int n = activeUsers.decrementAndGet();

        e.getSession().getServletContext()
                .setAttribute("activeUsers", n);

        System.out.println("Active users: " + n);
    }
}
