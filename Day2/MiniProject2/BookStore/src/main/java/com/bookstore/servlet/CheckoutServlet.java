
package com.bookstore.servlet;

import com.bookstore.model.Book;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {

            resp.sendRedirect(
                resp.encodeRedirectURL(req.getContextPath() + "/cart")
            );

            return;
        }

        Map<Integer, Integer> order =
                new LinkedHashMap<>(cart);

        session.setAttribute("orderSummary", order);

        cart.clear();

        resp.sendRedirect(
            resp.encodeRedirectURL(req.getContextPath() + "/checkout")
        );
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        HttpSession session = req.getSession(false);

        Map<Integer, Integer> order =
                (Map<Integer, Integer>) session.getAttribute("orderSummary");

        List<Book> books = (List<Book>)
                getServletContext().getAttribute("catalogue");

        var out = resp.getWriter();

        out.println("<html><head><title>Checkout</title></head>");
        out.println("<body style='font-family:Arial;background:#f5f5f5;'>");

        req.getRequestDispatcher("/header").include(req, resp);

        out.println("<h2 style='text-align:center;'>Order Summary</h2>");

        if (order == null || order.isEmpty()) {

            out.println("<p style='text-align:center;'>No recent order found.</p>");

        } else {

            out.println("<table border='1' cellpadding='12' "
                    + "style='margin:auto;background:white;border-collapse:collapse;'>");

            out.println("<tr><th>Book</th><th>Quantity</th>"
                    + "<th>Subtotal</th></tr>");

            double total = 0;

            for (Map.Entry<Integer, Integer> entry : order.entrySet()) {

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
                out.println("<td>" + quantity + "</td>");
                out.println("<td>Rs. "
                        + String.format("%.2f", subtotal) + "</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<h3 style='text-align:center;'>Grand Total: Rs. "
                    + String.format("%.2f", total) + "</h3>");

            out.println("<h3 style='text-align:center;color:green;'>"
                    + "Order Placed Successfully!</h3>");

            session.removeAttribute("orderSummary");
        }

        out.println("<p style='text-align:center;'><a href='"
                + resp.encodeURL(req.getContextPath() + "/catalog")
                + "'>Continue Shopping</a></p>");

        out.println("</body></html>");
    }
}
