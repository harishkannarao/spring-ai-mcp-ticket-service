package com.harishkannarao.ai.mcp.ticket.tool;

import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Service;

@Service
public class TicketMcpService {

    @McpTool(description = "Get ticket information by ticket ID")
    public String getTicketInfo(String ticketId) {
        return String.format("Ticket information for ID: %s", ticketId);
    }

    @McpTool(description = "Create a new ticket")
    public String createTicket(String title, String description) {
        return String.format("Created ticket with title: %s and description: %s", title, description);
    }
}