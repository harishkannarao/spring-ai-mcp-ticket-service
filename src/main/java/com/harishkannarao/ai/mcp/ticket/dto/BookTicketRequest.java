package com.harishkannarao.ai.mcp.ticket.dto;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

@JsonClassDescription("Request payload for booking ticket")
public record BookTicketRequest(
        @JsonProperty(required = true)
        @JsonPropertyDescription("The name of the movie to book tickets for")
        String movieName,
        @JsonProperty(required = true)
        @JsonPropertyDescription("The number of tickets to book")
        int count,
        @JsonProperty(required = false)
        @JsonPropertyDescription("The seat preference (e.g:, 'premium', 'standard', 'accessible')")
        String seatPreference) {
}