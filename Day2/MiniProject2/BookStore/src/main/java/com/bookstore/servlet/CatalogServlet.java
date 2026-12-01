
package com.bookstore.servlet;

import com.bookstore.model.Book;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class CatalogServlet extends HttpServlet {

    private String currency;

    @Override
    public void init() throws ServletException {

        currency = getServletConfig()
                .getInitParameter("currency");

        System.out.println("Catalogue Servlet Initialized!");
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        List<Book> books = (List<Book>)
                getServletContext().getAttribute("catalogue");

        AtomicInteger visits = (AtomicInteger)
                getServletContext().getAttribute("visitCount");

        int visitCount = visits.incrementAndGet();

        var out = resp.getWriter();

        out.println("<html><head><title>Book Catalogue</title></head>");
        out.println("<body style='font-family:Arial;background:#f5f5f5;'>");

        req.getRequestDispatcher("/header").include(req, resp);

        out.println("<h2 style='text-align:center;'>Available Books</h2>");

        out.println("<p style='text-align:center;'>Total Visits: "
                + visitCount + "</p>");

        out.println("<table border='1' cellpadding='12' "
                + "style='margin:auto;background:white;border-collapse:collapse;'>");

        out.println("<tr><th>ID</th><th>Title</th><th>Author</th>"
                + "<th>Price</th><th>Action</th></tr>");

        for (Book book : books) {

            out.println("<tr>");

            out.println("<td>" + book.getId() + "</td>");
            out.println("<td>" + book.getTitle() + "</td>");
            out.println("<td>" + book.getAuthor() + "</td>");

            out.println("<td>" + currency + " "
                    + String.format("%.2f", book.getPrice()) + "</td>");

            out.println("<td>");

            out.println("<form method='post' action='"
                    + resp.encodeURL(req.getContextPath() + "/cart")
                    + "'>");

            out.println("<input type='hidden' name='action' value='add'>");

            out.println("<input type='hidden' name='id' value='"
                    + book.getId() + "'>");

            out.println("<button type='submit'>Add to Cart</button>");

            out.println("</form>");

            out.println("</td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("</body></html>");
    }

    @Override
    public void destroy() {
        System.out.println("Catalogue Servlet Destroyed!");
    }
}
