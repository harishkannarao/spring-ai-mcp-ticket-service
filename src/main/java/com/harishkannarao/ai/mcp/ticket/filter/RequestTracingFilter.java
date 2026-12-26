package com.harishkannarao.ai.mcp.ticket.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;
import java.util.UUID;

public class RequestTracingFilter extends OncePerRequestFilter {
    private static final Logger log = LoggerFactory.getLogger(RequestTracingFilter.class);

    public static final String NAME = "requestIdFilterBean";
    public static final String PATH = "/*";
    public static final String CORRELATION_ID_KEY = "correlationId";
    public static final String CORRELATION_ID_HEADER = "X-Correlation-Id";


    @Override
    protected void doFilterInternal(
            HttpServletRequest httpServletRequest,
            @NonNull HttpServletResponse httpServletResponse,
            @NonNull FilterChain filterChain) throws ServletException, IOException {
        try {
            final String requestCorrelationId = httpServletRequest.getHeader(CORRELATION_ID_HEADER);
            if (Objects.isNull(requestCorrelationId)) {
                String generatedCorrelationId = UUID.randomUUID().toString();
                MDC.put(CORRELATION_ID_KEY, generatedCorrelationId);
                log.info("Generated correlation id {}", generatedCorrelationId);
                httpServletRequest.setAttribute(CORRELATION_ID_KEY, generatedCorrelationId);
				httpServletResponse.addHeader(CORRELATION_ID_HEADER, generatedCorrelationId);
            } else {
                MDC.put(CORRELATION_ID_KEY, requestCorrelationId);
                httpServletRequest.setAttribute(CORRELATION_ID_KEY, requestCorrelationId);
				httpServletResponse.addHeader(CORRELATION_ID_HEADER, requestCorrelationId);
            }

            filterChain.doFilter(httpServletRequest, httpServletResponse);
        } finally {
            MDC.clear();
        }
    }
}
