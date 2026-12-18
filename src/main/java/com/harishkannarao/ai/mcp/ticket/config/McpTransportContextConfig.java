package com.harishkannarao.ai.mcp.ticket.config;

import io.modelcontextprotocol.common.McpTransportContext;
import io.modelcontextprotocol.server.McpTransportContextExtractor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.ServerRequest;

import java.util.Map;

import static com.harishkannarao.ai.mcp.ticket.filter.ContentCachingLoggingFilter.CORRELATION_ID_KEY;

@Configuration
public class McpTransportContextConfig {

    @Bean
    public McpTransportContextExtractor<ServerRequest> mcpTransportContextExtractor() {
        return (ServerRequest request) -> {
            Object correlationId = request.servletRequest().getAttribute(CORRELATION_ID_KEY);
            if (correlationId == null || String.valueOf(correlationId).isBlank()) {
                return McpTransportContext.EMPTY;
            }
            return McpTransportContext.create(Map.of(CORRELATION_ID_KEY, correlationId));
        };
    }
}
