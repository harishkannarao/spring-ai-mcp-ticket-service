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
        String toolName = "createTicket";
        given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .header("Mcp-Protocol-Version", "2026-07-28")
                .header("Mcp-Method", "tools/call")
                .header("Mcp-Name", toolName)
                .body("""
                        {
                            "jsonrpc": "2.0",
                            "id": "%s",
                            "method": "tools/call",
                            "params": {
                              "name": "%s",
                              "arguments": {
                                "title": "Test Ticket Title",
                                "description": "This is a test ticket description"
                              },
                              "_meta": {
                                "io.modelcontextprotocol/protocolVersion": "2026-07-28",
                                "io.modelcontextprotocol/clientInfo": {
                                  "name": "rest-assured-client",
                                  "version": "1.0.0"
                                },
                                "io.modelcontextprotocol/clientCapabilities": {}
                              }
                            }
                          }
                        """.formatted(requestId, toolName))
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
                .body("result.isError", equalTo(false))
                .body("result.resultType", equalTo("complete"));
    }

    @Test
    void testGetTicketInfo() {
        String requestId = UUID.randomUUID().toString();
        String toolName = "getTicketInfo";
        given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .header("Mcp-Protocol-Version", "2026-07-28")
                .header("Mcp-Method", "tools/call")
                .header("Mcp-Name", toolName)
                .body("""
                        {
                            "jsonrpc": "2.0",
                            "id": "%s",
                            "method": "tools/call",
                            "params": {
                              "name": "%s",
                              "arguments": {
                                "ticketId": "12abc"
                              },
                              "_meta": {
                                "io.modelcontextprotocol/protocolVersion": "2026-07-28",
                                "io.modelcontextprotocol/clientInfo": {
                                  "name": "rest-assured-client",
                                  "version": "1.0.0"
                                },
                                "io.modelcontextprotocol/clientCapabilities": {}
                              }
                            }
                          }
                        """.formatted(requestId, toolName))
                .when()
                .post("/mcp")
                .then()
                .statusCode(200)
                .body("jsonrpc", equalTo("2.0"))
                .body("id", equalTo(requestId))
                .body("result.content", notNullValue())
                .body("result.content", hasSize(1))
                .body("result.content[0].type", equalTo("text"))
                .body("result.content[0].text", equalTo("""
                        {"ticketId":"12abc","ticketName":"ticket-name-12abc"}
                        """.strip()))
                .body("result.isError", equalTo(false))
                .body("result.resultType", equalTo("complete"));
    }
}