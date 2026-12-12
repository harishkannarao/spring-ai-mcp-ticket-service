package com.harishkannarao.ai.mcp.ticket.tool;

import com.harishkannarao.ai.mcp.ticket.config.McpTransportContextConfig;
import com.harishkannarao.ai.mcp.ticket.dto.BookTicketRequest;
import com.harishkannarao.ai.mcp.ticket.dto.BookTicketResponse;
import io.modelcontextprotocol.common.McpTransportContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.IntStream;

import static com.harishkannarao.ai.mcp.ticket.config.McpTransportContextConfig.CORRELATION_ID_KEY;

@Service
public class TicketBookingMcpService {

    private final Logger log = LoggerFactory.getLogger(this.getClass().getName());

    @McpTool(description = "Book movie tickets for a given movie", generateOutputSchema = true)
    public BookTicketResponse bookTicket(
            @McpToolParam(description = "Structured order request containing movieName, count and seatPreference")
            BookTicketRequest bookTicketRequest, McpTransportContext context) {
        try {
            String correlationId = Optional.ofNullable(context.get(CORRELATION_ID_KEY))
                    .map(String::valueOf)
                    .orElseGet(() -> UUID.randomUUID().toString());
            MDC.put(CORRELATION_ID_KEY, correlationId);
            log.info("Processing bookTicket {}", bookTicketRequest);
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
        } finally {
            MDC.clear();
        }
    }
}
