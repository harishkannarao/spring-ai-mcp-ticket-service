package com.harishkannarao.ai.mcp.ticket.integration;

import com.harishkannarao.ai.mcp.ticket.AbstractBaseIntegration;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class McpToolListIntegrationTest extends AbstractBaseIntegration {

    @Test
    void testRuntimeMcpToolList() {
        String requestId = UUID.randomUUID().toString();
        given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .header("Mcp-Protocol-Version", "2026-07-28")
                .header("Mcp-Method", "tools/list")
                .body("""
                        {
                            "jsonrpc": "2.0",
                            "id": "%s",
                            "method": "tools/list",
                            "params": {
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
                        """.formatted(requestId))
                .when()
                .post("/mcp")
                .then()
                .statusCode(200)
                .body("jsonrpc", equalTo("2.0"))
                .body("id", equalTo(requestId))
                .body("result.tools", notNullValue())
                .body("result.tools", hasSize(2))
                // Check first tool - createTicket
                .body("result.tools[0].name", equalTo("createTicket"))
                .body("result.tools[0].title", equalTo("createTicket"))
                .body("result.tools[0].description", equalTo("Create a new ticket"))
                .body("result.tools[0].inputSchema.$schema", equalTo("https://json-schema.org/draft/2020-12/schema"))
                .body("result.tools[0].inputSchema.type", equalTo("object"))
                .body("result.tools[0].inputSchema.required", hasItems("title", "description"))
                // Check second tool - getTicketInfo
                .body("result.tools[1].name", equalTo("getTicketInfo"))
                .body("result.tools[1].title", equalTo("getTicketInfo"))
                .body("result.tools[1].description", equalTo("Get ticket information by ticket ID"))
                .body("result.tools[1].inputSchema.$schema", equalTo("https://json-schema.org/draft/2020-12/schema"))
                .body("result.tools[1].inputSchema.type", equalTo("object"))
                .body("result.tools[1].inputSchema.required", hasItems("ticketId"));
    }
}