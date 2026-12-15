package com.test.employees.test.employess.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        long startTime = System.nanoTime();

        // HTTP Request
        log.info("========== HTTP REQUEST ==========");
        log.info("HTTP Method: {}", request.getMethod());
        log.info("Request URI: {}", sanitize(request.getRequestURI()));
        log.info("Content-Type: {}", sanitize(request.getHeader("Content-Type")));
        log.info("User-Agent: {}", sanitize(request.getHeader("User-Agent")));
        log.info("X-Correlation-ID: {}", sanitize(request.getHeader("X-Correlation-ID")));

        try {

            filterChain.doFilter(request, response);

        } finally {

            long duration = (System.nanoTime() - startTime) / 1_000_000;

            // HTTP Response
            log.info("========== HTTP RESPONSE =========");
            log.info("Request URI: {}", sanitize(request.getRequestURI()));
            log.info("X-Correlation-ID: {}", sanitize(request.getHeader("X-Correlation-ID")));
            log.info("HTTP Status: {}", response.getStatus());
            log.info("Response Content-Type: {}", sanitize(response.getContentType()));
            log.info("Execution Time: {} ms", duration);
            log.info("==================================");
        }
    }

    private String sanitize(String value) {
        if (value == null) {
            return "N/A";
        }

        String sanitized = value.replaceAll("\\p{Cntrl}", "_");

        return sanitized.substring(0, Math.min(sanitized.length(), 256));
    }
}