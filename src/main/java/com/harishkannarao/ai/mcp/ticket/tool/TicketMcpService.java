package com.harishkannarao.ai.mcp.ticket.tool;

import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

@Service
public class TicketMcpService {

    @McpTool(description = "Get ticket information by ticket ID")
    public String getTicketInfo(
            @McpToolParam(description = "The unique identifier of the ticket to retrieve")
            String ticketId) {
        return String.format("Ticket information for ID: %s", ticketId);
    }

    @McpTool(description = "Create a new ticket")
    public String createTicket(
            @McpToolParam(description = "The title of the new ticket")
            String title,
            @McpToolParam(description = "The detailed description of the ticket")
            String description) {
        return String.format("Created ticket with title: %s and description: %s", title, description);
    }
}