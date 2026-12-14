package com.harishkannarao.ai.mcp.ticket.config;

import io.modelcontextprotocol.common.McpTransportContext;
import io.modelcontextprotocol.server.McpTransportContextExtractor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.ServerRequest;

import java.util.Map;

@Configuration
public class McpTransportContextConfig {
    public static final String CORRELATION_ID_KEY = "correlationId";
    public static final String CORRELATION_ID_HEADER = "X-Correlation-Id";

    @Bean
    public McpTransportContextExtractor<ServerRequest> mcpTransportContextExtractor() {
        return (ServerRequest request) -> {
            String correlationId = request.headers().firstHeader(CORRELATION_ID_HEADER);
            if (correlationId == null || correlationId.isBlank()) {
                return McpTransportContext.EMPTY;
            }
            return McpTransportContext.create(Map.of(CORRELATION_ID_KEY, correlationId));
        };
    }
}
