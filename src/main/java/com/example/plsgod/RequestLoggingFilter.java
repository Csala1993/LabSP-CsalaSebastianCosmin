package com.example.plsgod;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;
import java.util.UUID;
import java.util.logging.Logger;

/** Log "înainte/după" pentru fiecare request — exemplu de verigă în lanțul de procesare. */
@Component
public class RequestLoggingFilter extends OncePerRequestFilter {
    private static final Logger LOG = Logger.getLogger(RequestLoggingFilter.class.getName());

    @Override
    protected void doFilterInternal(
            HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String rid = UUID.randomUUID().toString().substring(0, 8);
        long start = System.currentTimeMillis();
        LOG.info(() -> String.format("[req:%s] --> %s %s at %s",
                rid, request.getMethod(), request.getRequestURI(), Instant.now()));

        try {
            filterChain.doFilter(request, response);
        } finally {
            long took = System.currentTimeMillis() - start;
            LOG.info(() -> String.format("[req:%s] <-- %s %s => %d (%d ms)",
                    rid, request.getMethod(), request.getRequestURI(), response.getStatus(), took));
        }
    }
}
