package com.harishkannarao.ai.mcp.ticket.integration;

import ch.qos.logback.classic.Level;
import com.harishkannarao.ai.mcp.ticket.AbstractBaseIT;
import com.harishkannarao.ai.mcp.ticket.AbstractBaseWithBookingDisabledIT;
import com.harishkannarao.ai.mcp.ticket.filter.ContentCachingLoggingFilter;
import com.harishkannarao.ai.mcp.ticket.tool.TicketBookingMcpService;
import com.harishkannarao.ai.mcp.ticket.util.LogbackTestListAppender;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import static com.harishkannarao.ai.mcp.ticket.filter.ContentCachingLoggingFilter.CORRELATION_ID_HEADER;
import static com.harishkannarao.ai.mcp.ticket.filter.ContentCachingLoggingFilter.CORRELATION_ID_KEY;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

class TicketBookingMcpServiceDisabledIT extends AbstractBaseWithBookingDisabledIT {

    @Test
    void testRuntimeMcpToolList_does_not_show_booking_service() throws Exception {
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

        String expectedJson = Files
                .readString(Paths.get("src/test/resources/test_data/expected-tool-list-booking-disabled-response.json"))
                .formatted(requestId);

        JSONAssert.assertEquals(expectedJson, actualJson, JSONCompareMode.NON_EXTENSIBLE);
    }


    @Test
    void testBookTicket_returns_error_when_disabled() throws Exception {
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

        String correlationId = UUID.randomUUID().toString();
        String actualJson = given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .header(CORRELATION_ID_HEADER, correlationId)
                .header("Mcp-Protocol-Version", "2026-07-28")
                .header("Mcp-Method", "tools/call")
                .header("Mcp-Name", toolName)
                .body(requestJson)
                .when()
                .post("/mcp")
                .then()
                .statusCode(400)
                .and()
                .extract()
                .response()
                .asPrettyString();

        // Use lenient comparison to only check the important fields
        String expectedJson = """
                {
                      "jsonrpc": "2.0",
                      "id": "%s",
                      "error": {
                          "code": -32602,
                          "message": "Unknown tool: bookTicket"
                      }
                  }
                """.formatted(requestId);

        JSONAssert.assertEquals(expectedJson, actualJson, JSONCompareMode.LENIENT);
    }
}