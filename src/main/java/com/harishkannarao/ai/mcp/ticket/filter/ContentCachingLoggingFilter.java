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
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.UUID;

public class ContentCachingLoggingFilter extends OncePerRequestFilter {
    public static final String CORRELATION_ID_KEY = "correlationId";
    public static final String CORRELATION_ID_HEADER = "X-Correlation-Id";
    private static final Logger log = LoggerFactory.getLogger(ContentCachingLoggingFilter.class);
    private static final int MAX_LOG_BYTES = 100 * 1024; // 100 KB cap

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {
        ContentCachingRequestWrapper requestWrapper = new ContentCachingRequestWrapper(request, MAX_LOG_BYTES);
        ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(response);

        long startNs = System.nanoTime();
        try {
            String requestCorrelationId = requestWrapper.getHeader(CORRELATION_ID_HEADER);
            if (Objects.isNull(requestCorrelationId)) {
                String generatedCorrelationId = UUID.randomUUID().toString();
                MDC.put(CORRELATION_ID_KEY, generatedCorrelationId);
                log.info("Generated correlation id {}", generatedCorrelationId);
                request.setAttribute(CORRELATION_ID_KEY, generatedCorrelationId);
            } else {
                MDC.put(CORRELATION_ID_KEY, requestCorrelationId);
                request.setAttribute(CORRELATION_ID_KEY, requestCorrelationId);
            }

            filterChain.doFilter(requestWrapper, responseWrapper);
        } finally {
            long durationMs = (System.nanoTime() - startNs) / 1_000_000;
            String reqBody = extractPayload(requestWrapper.getContentAsByteArray(), request.getCharacterEncoding());
            String resBody = extractPayload(responseWrapper.getContentAsByteArray(), response.getCharacterEncoding());

            log.atInfo()
                    .addKeyValue("status", responseWrapper.getStatus())
                    .addKeyValue("latency", durationMs)
                    .addKeyValue("reqMethod", request.getMethod())
                    .addKeyValue("reqURI", request.getRequestURI())
                    .log("{} {} -> {} ({} ms) | req={} | res={}",
                    request.getMethod(),
                    request.getRequestURI(),
                    responseWrapper.getStatus(),
                    durationMs,
                    reqBody,
                    resBody);
            MDC.clear();
            // Required: writes cached response bytes back to the actual client response
            responseWrapper.copyBodyToResponse();
        }
    }

    private String extractPayload(byte[] bytes, String encoding) {
        if (bytes == null || bytes.length == 0) {
            return "";
        }
        Charset charset = encoding != null ? Charset.forName(encoding) : StandardCharsets.UTF_8;
        return new String(bytes, charset);
    }
}
