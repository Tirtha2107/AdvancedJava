package com.bookstore.servlet;
import com.bookstore.model.Book;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        String action = req.getParameter("action");

        try {

            int id = Integer.parseInt(req.getParameter("id"));

            List<Book> books = (List<Book>)
                    getServletContext().getAttribute("catalogue");

            boolean exists = books.stream()
                    .anyMatch(book -> book.getId() == id);

            if (!exists) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Book not found");
                return;
            }

            if ("add".equals(action)) {

                cart.merge(id, 1, Integer::sum);

            } else if ("remove".equals(action)) {

                cart.remove(id);
            }

        } catch (NumberFormatException e) {

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid book ID");
            return;
        }

        resp.sendRedirect(
            resp.encodeRedirectURL(req.getContextPath() + "/cart")
        );
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        HttpSession session = req.getSession(false);

        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        List<Book> books = (List<Book>)
                getServletContext().getAttribute("catalogue");

        var out = resp.getWriter();

        out.println("<html><head><title>My Cart</title></head>");
        out.println("<body style='font-family:Arial;background:#f5f5f5;'>");

        req.getRequestDispatcher("/header").include(req, resp);

        out.println("<h2 style='text-align:center;'>My Shopping Cart</h2>");

        out.println("<table border='1' cellpadding='12' "
                + "style='margin:auto;background:white;border-collapse:collapse;'>");

        out.println("<tr><th>Book</th><th>Price</th>"
                + "<th>Quantity</th><th>Subtotal</th><th>Action</th></tr>");

        double total = 0;

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

            int id = entry.getKey();
            int quantity = entry.getValue();

            Book book = books.stream()
                    .filter(b -> b.getId() == id)
                    .findFirst().orElse(null);

            if (book == null) {
                continue;
            }

            double subtotal = book.getPrice() * quantity;
            total += subtotal;

            out.println("<tr>");

            out.println("<td>" + book.getTitle() + "</td>");
            out.println("<td>Rs. " + book.getPrice() + "</td>");
            out.println("<td>" + quantity + "</td>");
            out.println("<td>Rs. " + String.format("%.2f", subtotal) + "</td>");

            out.println("<td>");

            out.println("<form method='post' action='"
                    + resp.encodeURL(req.getContextPath() + "/cart")
                    + "'>");

            out.println("<input type='hidden' name='action' value='remove'>");

            out.println("<input type='hidden' name='id' value='"
                    + id + "'>");

            out.println("<button type='submit'>Remove</button>");

            out.println("</form>");

            out.println("</td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<h3 style='text-align:center;'>Total: Rs. "
                + String.format("%.2f", total) + "</h3>");

        if (cart.isEmpty()) {

            out.println("<p style='text-align:center;'>Your cart is empty.</p>");

        } else {

            out.println("<form method='post' action='"
                    + resp.encodeURL(req.getContextPath() + "/checkout")
                    + "' style='text-align:center;'>");

            out.println("<button type='submit'>Checkout</button>");

            out.println("</form>");
        }

        out.println("<p style='text-align:center;'><a href='"
                + resp.encodeURL(req.getContextPath() + "/catalog")
                + "'>Continue Shopping</a></p>");

        out.println("</body></html>");
    }
}
