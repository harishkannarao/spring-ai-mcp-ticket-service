package com.harishkannarao.ai.mcp.ticket.tool;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TicketMcpServiceTest {

    private final TicketMcpService ticketService = new TicketMcpService();

    @Test
    void getTicketInfoShouldReturnFormattedString() {
        String result = ticketService.getTicketInfo("TKT-12345");
        assertThat(result).isEqualTo("Ticket information for ID: TKT-12345");
    }

    @Test
    void createTicketShouldReturnFormattedString() {
        String result = ticketService.createTicket("Test Ticket", "This is a test description");
        assertThat(result).isEqualTo("Created ticket with title: Test Ticket and description: This is a test description");
    }
}