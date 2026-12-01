package com.example;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;

@WebFilter("/*")
public class LogFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;

        long start = System.currentTimeMillis();

        System.out.println("Request: " + request.getMethod()
                + " " + request.getRequestURI());

        // Pass request to the next filter or servlet
        chain.doFilter(req, resp);

        long time = System.currentTimeMillis() - start;

        System.out.println("Took " + time + " ms");
    }
}
