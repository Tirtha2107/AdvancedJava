package com.bookstore.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

public class LogFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        long startTime = System.currentTimeMillis();

        System.out.println("Requested URL: " + req.getRequestURI());

        chain.doFilter(request, response);

        long endTime = System.currentTimeMillis();

        System.out.println(
            "Request Processing Time: "
            + (endTime - startTime) + " ms"
        );
    }
}
