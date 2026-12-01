package com.harishkannarao.ai.mcp.ticket.integration;

import com.harishkannarao.ai.mcp.ticket.AbstractBaseIntegration;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class TicketMcpServiceIntegrationTest extends AbstractBaseIntegration {

    @Test
    void testCreateTicket() {
        String requestId = UUID.randomUUID().toString();
        given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .body("""
                {
                    "jsonrpc": "2.0",
                    "id": "%s",
                    "method": "tools/call",
                    "params": {
                      "name": "createTicket",
                      "arguments": {
                        "title": "Test Ticket Title",
                        "description": "This is a test ticket description"
                      }
                    }
                  }
                """.formatted(requestId))
                .when()
                .post("/mcp")
                .then()
                .statusCode(200)
                .body("jsonrpc", equalTo("2.0"))
                .body("id", equalTo(requestId))
                .body("result.content", notNullValue())
                .body("result.content", hasSize(1))
                .body("result.content[0].type", equalTo("text"))
                .body("result.content[0].text", equalTo("Created ticket with title: Test Ticket Title and description: This is a test ticket description"))
                .body("result.isError", equalTo(false));
    }

    @Test
    void testGetTicketInfo() {
        String requestId = UUID.randomUUID().toString();
        given()
            .contentType("application/json")
            .accept("application/json, text/event-stream")
            .body("""
                {
                    "jsonrpc": "2.0",
                    "id": "%s",
                    "method": "tools/call",
                    "params": {
                      "name": "getTicketInfo",
                      "arguments": {
                        "ticketId": "12abc"
                      }
                    }
                  }
                """.formatted(requestId))
        .when()
            .post("/mcp")
        .then()
            .statusCode(200)
            .body("jsonrpc", equalTo("2.0"))
            .body("id", equalTo(requestId))
            .body("result.content", notNullValue())
            .body("result.content", hasSize(1))
            .body("result.content[0].type", equalTo("text"))
            .body("result.content[0].text", equalTo("Ticket information for ID: 12abc"))
            .body("result.isError", equalTo(false));
    }
}