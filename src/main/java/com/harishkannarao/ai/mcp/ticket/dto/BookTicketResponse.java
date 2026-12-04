package com.harishkannarao.ai.mcp.ticket.dto;

import java.util.List;

public record BookTicketResponse(boolean booked, List<String> seats) {
}