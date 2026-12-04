package com.harishkannarao.ai.mcp.ticket.integration;

import com.harishkannarao.ai.mcp.ticket.AbstractBaseIntegration;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class McpToolListIntegrationTest extends AbstractBaseIntegration {

    @Test
    void testRuntimeMcpToolList() throws Exception{
        String requestId = UUID.randomUUID().toString();
        String requestJson = """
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
                """.formatted(requestId);
        String actualJson = given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .header("Mcp-Protocol-Version", "2026-07-28")
                .header("Mcp-Method", "tools/list")
                .body(requestJson)
                .when()
                .post("/mcp")
                .then()
                .statusCode(200)
                .and()
                .extract()
                .response()
                .asPrettyString();

        String expectedJson = """
                {
                     "jsonrpc": "2.0",
                     "id": "%s",
                     "result": {
                         "tools": [
                             {
                                 "name": "bookTicket",
                                 "title": "bookTicket",
                                 "description": "Book movie tickets for a given movie",
                                 "inputSchema": {
                                     "$schema": "https://json-schema.org/draft/2020-12/schema",
                                     "type": "object",
                                     "properties": {
                                         "bookTicketRequest": {
                                             "type": "object",
                                             "properties": {
                                                 "count": {
                                                     "type": "integer",
                                                     "format": "int32",
                                                     "description": "The number of tickets to book"
                                                 },
                                                 "movieName": {
                                                     "type": "string",
                                                     "description": "The name of the movie to book tickets for"
                                                 },
                                                 "seatPreference": {
                                                     "type": "string",
                                                     "description": "The seat preference (e.g:, 'premium', 'standard', 'accessible')"
                                                 }
                                             },
                                             "required": [
                                                 "count",
                                                 "movieName"
                                             ],
                                             "description": "Structured order request containing movieName, count and seatPreference"
                                         }
                                     },
                                     "required": [
                                         "bookTicketRequest"
                                     ]
                                 },
                                 "outputSchema": {
                                     "$schema": "https://json-schema.org/draft/2020-12/schema",
                                     "type": "object",
                                     "properties": {
                                         "booked": {
                                             "type": "boolean"
                                         },
                                         "seats": {
                                             "type": "array",
                                             "items": {
                                                 "type": "string"
                                             }
                                         }
                                     },
                                     "required": [
                                         "booked",
                                         "seats"
                                     ]
                                 },
                                 "annotations": {
                                     "title": "",
                                     "readOnlyHint": false,
                                     "destructiveHint": true,
                                     "idempotentHint": false,
                                     "openWorldHint": true
                                 }
                             },
                             {
                                 "name": "createTicket",
                                 "title": "createTicket",
                                 "description": "Create a new ticket",
                                 "inputSchema": {
                                     "$schema": "https://json-schema.org/draft/2020-12/schema",
                                     "type": "object",
                                     "properties": {
                                         "title": {
                                             "type": "string",
                                             "description": "The title of the new ticket"
                                         },
                                         "description": {
                                             "type": "string",
                                             "description": "The detailed description of the ticket"
                                         }
                                     },
                                     "required": [
                                         "title",
                                         "description"
                                     ]
                                 },
                                 "annotations": {
                                     "title": "",
                                     "readOnlyHint": false,
                                     "destructiveHint": true,
                                     "idempotentHint": false,
                                     "openWorldHint": true
                                 }
                             },
                             {
                                 "name": "getTicketInfo",
                                 "title": "getTicketInfo",
                                 "description": "Get ticket information by ticket ID",
                                 "inputSchema": {
                                     "$schema": "https://json-schema.org/draft/2020-12/schema",
                                     "type": "object",
                                     "properties": {
                                         "ticketId": {
                                             "type": "string",
                                             "description": "The unique identifier of the ticket to retrieve"
                                         }
                                     },
                                     "required": [
                                         "ticketId"
                                     ]
                                 },
                                 "outputSchema": {
                                     "$schema": "https://json-schema.org/draft/2020-12/schema",
                                     "type": "object",
                                     "properties": {
                                         "ticketId": {
                                             "type": "string"
                                         },
                                         "ticketName": {
                                             "type": "string"
                                         }
                                     },
                                     "required": [
                                         "ticketId",
                                         "ticketName"
                                     ]
                                 },
                                 "annotations": {
                                     "title": "",
                                     "readOnlyHint": false,
                                     "destructiveHint": true,
                                     "idempotentHint": false,
                                     "openWorldHint": true
                                 }
                             }
                         ],
                         "ttlMs": 0,
                         "cacheScope": "private",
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
}