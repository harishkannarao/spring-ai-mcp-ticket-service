package com.harishkannarao.ai.mcp.ticket.tool;

import com.harishkannarao.ai.mcp.ticket.dto.TicketInfo;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

@Service
public class TicketMcpService {

    @McpTool(description = "Get ticket information by ticket ID", generateOutputSchema = true)
    public TicketInfo getTicketInfo(
            @McpToolParam(description = "The unique identifier of the ticket to retrieve")
            String ticketId) {
        return new TicketInfo(ticketId, "ticket-name-%s".formatted(ticketId));
    }

    @McpTool(description = "Create a new ticket", generateOutputSchema = true)
    public String createTicket(
            @McpToolParam(description = "The title of the new ticket")
            String title,
            @McpToolParam(description = "The detailed description of the ticket")
            String description) {
        return String.format("Created ticket with title: %s and description: %s", title, description);
    }
}