package com.harishkannarao.ai.mcp.ticket.tool;

import ch.qos.logback.classic.Level;
import com.harishkannarao.ai.mcp.ticket.dto.BookTicketRequest;
import com.harishkannarao.ai.mcp.ticket.dto.BookTicketResponse;
import com.harishkannarao.ai.mcp.ticket.util.LogbackTestListAppender;
import io.modelcontextprotocol.common.McpTransportContext;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Map;
import java.util.UUID;

import static com.harishkannarao.ai.mcp.ticket.filter.ContentCachingLoggingFilter.CORRELATION_ID_KEY;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TicketBookingMcpServiceTest {

    private final TicketBookingMcpService ticketService = new TicketBookingMcpService();
    private final LogbackTestListAppender appender = new LogbackTestListAppender(
            TicketBookingMcpService.class.getName(), Level.INFO);

    @BeforeEach
    void setUp() {
        appender.startLogsCapture();
    }

    @AfterEach
    void tearDown() {
        appender.stopLogsCapture();
    }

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
    void bookTicketShouldReturnBookedFalseAndEmptySeatListWhenCountIsZero() {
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

    @ParameterizedTest
    @ValueSource(ints = {-1, -5, -10})
    void bookTicketShouldThrowIllegalArgumentExceptionWhenCountIsNegative(int negativeCount) {
        // Given
        String movieName = "The Matrix";
        String seatPreference = "standard";
        
        BookTicketRequest request = new BookTicketRequest(movieName, negativeCount, seatPreference);
        
        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> 
            ticketService.bookTicket(request, McpTransportContext.EMPTY));
        
        assertThat(exception.getMessage()).contains("Invalid count " + negativeCount);
    }

    @Test
    void bookTicketShouldGenerateSeatsWithDefaultStandardWhenSeatPreferenceIsNull() {
        // Given
        String movieName = "Inception";
        int count = 2;

        BookTicketRequest request = new BookTicketRequest(movieName, count, null);
        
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

    @Test
    void bookTicketShouldSetCorrelationIdInMdcWhenProvidedInContext() {
        // Given
        String movieName = "The Matrix";
        int count = 3;
        String seatPreference = "premium";
        String correlationId = UUID.randomUUID().toString();
        
        BookTicketRequest request = new BookTicketRequest(movieName, count, seatPreference);
        McpTransportContext context = McpTransportContext.create(Map.of(CORRELATION_ID_KEY, correlationId));
        
        // When
        BookTicketResponse result = ticketService.bookTicket(request, context);
        
        // Then
        assertThat(result.booked()).isTrue();
        assertThat(result.seats()).hasSize(3);
        
        // Verify correlation ID
        assertThat(appender.getLogs())
                .anySatisfy(log -> assertThat(log.getFormattedMessage())
                        .contains("Processing bookTicket")
                        .contains("correlationId")
                        .contains(correlationId));
    }
}