package com.harishkannarao.ai.mcp.ticket.tool;

import com.harishkannarao.ai.mcp.ticket.dto.BookTicketRequest;
import com.harishkannarao.ai.mcp.ticket.dto.BookTicketResponse;
import io.modelcontextprotocol.common.McpTransportContext;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TicketBookingMcpServiceTest {

    private final TicketBookingMcpService ticketService = new TicketBookingMcpService();

    @Test
    void bookTicketShouldReturnBookedTrueAndSeatListWhenValidRequest() {
        // Given
        String movieName = "The Matrix";
        int count = 3;
        String seatPreference = "premium";
        
        BookTicketRequest request = new BookTicketRequest(movieName, count, seatPreference);
        
        // When
        BookTicketResponse result = ticketService.bookTicket(request, McpTransportContext.EMPTY);
        
        // Then
        assertThat(result.booked()).isTrue();
        assertThat(result.seats()).hasSize(3);
        assertThat(result.seats()).containsExactly("THE-P-1", "THE-P-2", "THE-P-3");
    }

    @Test
    void bookTicketShouldReturnBookedFalseAndEmptySeatListWhenCountIsZeroOrNegative() {
        // Given
        String movieName = "The Matrix";
        int count = 0;
        String seatPreference = "standard";
        
        BookTicketRequest request = new BookTicketRequest(movieName, count, seatPreference);
        
        // When
        BookTicketResponse result = ticketService.bookTicket(request, McpTransportContext.EMPTY);
        
        // Then
        assertThat(result.booked()).isFalse();
        assertThat(result.seats()).isEmpty();
    }

    @Test
    void bookTicketShouldGenerateSeatsWithDefaultStandardWhenSeatPreferenceIsNull() {
        // Given
        String movieName = "Inception";
        int count = 2;
        String seatPreference = null;
        
        BookTicketRequest request = new BookTicketRequest(movieName, count, seatPreference);
        
        // When
        BookTicketResponse result = ticketService.bookTicket(request, McpTransportContext.EMPTY);
        
        // Then
        assertThat(result.booked()).isTrue();
        assertThat(result.seats()).hasSize(2);
        assertThat(result.seats()).containsExactly("INC-S-1", "INC-S-2");
    }

    @Test
    void bookTicketShouldHandleShortMovieNames() {
        // Given
        String movieName = "A";
        int count = 1;
        String seatPreference = "accessible";
        
        BookTicketRequest request = new BookTicketRequest(movieName, count, seatPreference);
        
        // When
        BookTicketResponse result = ticketService.bookTicket(request, McpTransportContext.EMPTY);
        
        // Then
        assertThat(result.booked()).isTrue();
        assertThat(result.seats()).hasSize(1);
        assertThat(result.seats()).containsExactly("A-A-1");
    }
}