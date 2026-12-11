package com.harishkannarao.ai.mcp.ticket.tool;

import com.harishkannarao.ai.mcp.ticket.config.McpTransportContextConfig;
import com.harishkannarao.ai.mcp.ticket.dto.BookTicketRequest;
import com.harishkannarao.ai.mcp.ticket.dto.BookTicketResponse;
import io.modelcontextprotocol.common.McpTransportContext;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.IntStream;

@Service
public class TicketBookingMcpService {

    @McpTool(description = "Book movie tickets for a given movie", generateOutputSchema = true)
    public BookTicketResponse bookTicket(
            @McpToolParam(description = "Structured order request containing movieName, count and seatPreference")
            BookTicketRequest bookTicketRequest, McpTransportContext context) {
        Object correlationId = context.get(McpTransportContextConfig.CORRELATION_ID_KEY);
        System.out.println("correlationId = " + correlationId);
        if (bookTicketRequest.count() <= 0) {
            return new BookTicketResponse(false, List.of());
        }

        // Generate seat numbers for the booked tickets
        List<String> seats = IntStream.range(0, bookTicketRequest.count())
                .mapToObj(i -> String.format("%s-%s-%d",
                        bookTicketRequest.movieName().substring(0, Math.min(3, bookTicketRequest.movieName().length())).toUpperCase(),
                        bookTicketRequest.seatPreference() != null ? bookTicketRequest.seatPreference().substring(0, 1).toUpperCase() : "S",
                        i + 1))
                .toList();

        return new BookTicketResponse(true, seats);
    }
}
