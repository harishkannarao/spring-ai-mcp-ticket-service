package com.harishkannarao.ai.mcp.ticket.resource;

import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class RuntimeMcpResource {
    @McpResource(
            uri = "info://runtime",
            name = "Runtime Info",
            description = "Java and Spring AI runtime summary"
    )
    public String runtimeInfo() {
        return "Java " + Runtime.version() + " | Stateless HTTP MCP";
    }
}
