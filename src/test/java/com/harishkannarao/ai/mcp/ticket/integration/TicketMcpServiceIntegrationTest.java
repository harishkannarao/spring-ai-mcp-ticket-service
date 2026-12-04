package com.harishkannarao.ai.mcp.ticket.integration;

import com.harishkannarao.ai.mcp.ticket.AbstractBaseIntegration;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

import java.util.UUID;

import static io.restassured.RestAssured.given;

class TicketMcpServiceIntegrationTest extends AbstractBaseIntegration {

    @Test
    void testCreateTicket() throws Exception {
        String requestId = UUID.randomUUID().toString();
        String toolName = "createTicket";
        String requestJson = """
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
                """.formatted(requestId, toolName);

        String actualJson = given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .header("Mcp-Protocol-Version", "2026-07-28")
                .header("Mcp-Method", "tools/call")
                .header("Mcp-Name", toolName)
                .body(requestJson)
                .when()
                .post("/mcp")
                .then()
                .statusCode(200)
                .and()
                .extract()
                .response()
                .asPrettyString();

        // Use strict comparison but only check the important fields
        String expectedJson = """
                {
                     "jsonrpc": "2.0",
                     "id": "%s",
                     "result": {
                         "content": [
                             {
                                 "type": "text",
                                 "text": "Created ticket with title: Test Ticket Title and description: This is a test ticket description"
                             }
                         ],
                         "isError": false,
                         "resultType": "complete",
                         "_meta": {
                             "io.modelcontextprotocol/serverInfo": {
                                 "name": "modern-spec-mcp-server",
                                 "version": "1.0.0"
                             }
                         }
                     }
                 }
                """.formatted(requestId);

        JSONAssert.assertEquals(expectedJson, actualJson, JSONCompareMode.NON_EXTENSIBLE);
    }

    @Test
    void testGetTicketInfo() throws Exception {
        String requestId = UUID.randomUUID().toString();
        String toolName = "getTicketInfo";
        String requestJson = """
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
                """.formatted(requestId, toolName);

        String actualJson = given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .header("Mcp-Protocol-Version", "2026-07-28")
                .header("Mcp-Method", "tools/call")
                .header("Mcp-Name", toolName)
                .body(requestJson)
                .when()
                .post("/mcp")
                .then()
                .statusCode(200)
                .and()
                .extract()
                .response()
                .asPrettyString();

        // Use strict comparison but only check the important fields
        String expectedJson = """
                {
                     "jsonrpc": "2.0",
                     "id": "%s",
                     "result": {
                         "structuredContent": {
                             "ticketId": "12abc",
                             "ticketName": "ticket-name-12abc"
                         },
                         "isError": false,
                         "resultType": "complete",
                         "_meta": {
                             "io.modelcontextprotocol/serverInfo": {
                                 "name": "modern-spec-mcp-server",
                                 "version": "1.0.0"
                             }
                         }
                     }
                 }
                """.formatted(requestId);

        JSONAssert.assertEquals(expectedJson, actualJson, JSONCompareMode.LENIENT);
    }
}