package com.harishkannarao.ai.mcp.ticket.configuration;

import com.harishkannarao.ai.mcp.ticket.tool.TicketService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolCallbackProviderConfig {
    @Bean
    public ToolCallbackProvider weatherTools(TicketService ticketService) {
        return MethodToolCallbackProvider.builder().toolObjects(ticketService).build();
    }
}
