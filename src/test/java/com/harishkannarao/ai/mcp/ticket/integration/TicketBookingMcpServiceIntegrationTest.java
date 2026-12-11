package com.harishkannarao.ai.mcp.ticket.integration;

import com.harishkannarao.ai.mcp.ticket.AbstractBaseIntegration;
import com.harishkannarao.ai.mcp.ticket.config.McpTransportContextConfig;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

import java.util.UUID;

import static io.restassured.RestAssured.given;

class TicketBookingMcpServiceIntegrationTest extends AbstractBaseIntegration {

    @Test
    void testBookTicket_withOptionalFields() throws Exception {
        String requestId = UUID.randomUUID().toString();
        String toolName = "bookTicket";
        String requestJson = """
                {
                    "jsonrpc": "2.0",
                    "id": "%s",
                    "method": "tools/call",
                    "params": {
                      "name": "%s",
                      "arguments": {
                        "bookTicketRequest": {
                          "movieName": "test-movie-name",
                          "count": 3,
                          "seatPreference": "standard seat"
                        }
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
                .header(McpTransportContextConfig.CORRELATION_ID_HEADER, UUID.randomUUID().toString())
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

        // Use lenient comparison to only check the important fields
        String expectedJson = """
                {
                     "jsonrpc": "2.0",
                     "id": "%s",
                     "result": {
                         "structuredContent": {
                             "booked": true,
                             "seats": ["TES-S-1", "TES-S-2", "TES-S-3"]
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

    @Test
    void testBookTicket_withMandatoryFields() throws Exception {
        String requestId = UUID.randomUUID().toString();
        String toolName = "bookTicket";
        String requestJson = """
                {
                    "jsonrpc": "2.0",
                    "id": "%s",
                    "method": "tools/call",
                    "params": {
                      "name": "%s",
                      "arguments": {
                        "bookTicketRequest": {
                          "movieName": "test-movie-name",
                          "count": 3
                        }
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

        // Use lenient comparison to only check the important fields
        String expectedJson = """
                {
                     "jsonrpc": "2.0",
                     "id": "%s",
                     "result": {
                         "structuredContent": {
                             "booked": true,
                             "seats": ["TES-S-1", "TES-S-2", "TES-S-3"]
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

    @Test
    void testBookTicketWithZeroCount() throws Exception {
        String requestId = UUID.randomUUID().toString();
        String toolName = "bookTicket";
        String requestJson = """
                {
                    "jsonrpc": "2.0",
                    "id": "%s",
                    "method": "tools/call",
                    "params": {
                      "name": "%s",
                      "arguments": {
                        "bookTicketRequest": {
                          "movieName": "testMovie",
                          "count": 0,
                          "seatPreference": "standard"
                        }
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

        // Use lenient comparison to only check the important fields
        String expectedJson = """
                {
                     "jsonrpc": "2.0",
                     "id": "%s",
                     "result": {
                         "structuredContent": {
                             "booked": false,
                             "seats": []
                         },
                         "isError": false,
                         "resultType": "complete"
                     }
                 }
                """.formatted(requestId);

        JSONAssert.assertEquals(expectedJson, actualJson, JSONCompareMode.LENIENT);
    }
}