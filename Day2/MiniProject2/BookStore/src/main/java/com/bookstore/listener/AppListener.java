package com.bookstore.listener;

import com.bookstore.model.Book;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import jakarta.servlet.annotation.WebListener;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {

    @Override
    public void contextInitialized(ServletContextEvent e) {

        ServletContext context = e.getServletContext();

        List<Book> books = new ArrayList<>();

        books.add(new Book(1, "Head First Java", "Kathy Sierra", 650));
        books.add(new Book(2, "Effective Java", "Joshua Bloch", 720));
        books.add(new Book(3, "Clean Code", "Robert Martin", 590));
        books.add(new Book(4, "The Alchemist", "Paulo Coelho", 450));
        books.add(new Book(5, "Rich Dad Poor Dad", "Robert Kiyosaki", 399));
        books.add(new Book(6, "Atomic Habits", "James Clear", 550));

        context.setAttribute("catalogue", books);

        context.setAttribute("activeUsers", new AtomicInteger(0));

        context.setAttribute("visitCount", new AtomicInteger(0));

        System.out.println("Online Book Store Started!");
        System.out.println("Book Catalogue Loaded Successfully.");
    }

    @Override
    public void sessionCreated(HttpSessionEvent e) {

        AtomicInteger count = (AtomicInteger)
                e.getSession().getServletContext().getAttribute("activeUsers");

        count.incrementAndGet();
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent e) {

        AtomicInteger count = (AtomicInteger)
                e.getSession().getServletContext().getAttribute("activeUsers");

        count.decrementAndGet();
    }

    @Override
    public void contextDestroyed(ServletContextEvent e) {
        System.out.println("Online Book Store Stopped!");
    }
}
