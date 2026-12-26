package com.harishkannarao.ai.mcp.ticket.integration;

import ch.qos.logback.classic.Level;
import com.harishkannarao.ai.mcp.ticket.AbstractBaseIT;
import com.harishkannarao.ai.mcp.ticket.filter.AccessLoggingFilter;
import com.harishkannarao.ai.mcp.ticket.tool.TicketBookingMcpService;
import com.harishkannarao.ai.mcp.ticket.util.LogbackTestListAppender;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

import java.util.UUID;

import static com.harishkannarao.ai.mcp.ticket.filter.RequestTracingFilter.CORRELATION_ID_HEADER;
import static com.harishkannarao.ai.mcp.ticket.filter.RequestTracingFilter.CORRELATION_ID_KEY;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

class TicketBookingMcpServiceIT extends AbstractBaseIT {

    private final LogbackTestListAppender mcpAppender = new LogbackTestListAppender(
            TicketBookingMcpService.class.getName(), Level.INFO);
    private final LogbackTestListAppender filterAppender = new LogbackTestListAppender(
            AccessLoggingFilter.class.getName(), Level.INFO);

    @BeforeEach
    void setUp() {
        mcpAppender.startLogsCapture();
        filterAppender.startLogsCapture();
    }

    @AfterEach
    void tearDown() {
        mcpAppender.stopLogsCapture();
        filterAppender.stopLogsCapture();
    }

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

        assertThat(mcpAppender.getLogs())
                .anySatisfy(log -> {
                    assertThat(log.getFormattedMessage())
                            .contains("Processing bookTicket")
                            .contains("correlationId")
                            .contains(correlationId);
                    assertThat(log.getMDCPropertyMap()).containsEntry(CORRELATION_ID_KEY, correlationId);
                });
        assertThat(filterAppender.getLogs())
                .anySatisfy(log -> {
                    assertThat(log.getFormattedMessage())
                            .contains("req=")
                            .contains(requestId);
                    assertThat(log.getKeyValuePairs())
                            .anySatisfy(keyValuePair -> {
                                assertThat(keyValuePair.key).isEqualTo("reqURI");
                                assertThat(keyValuePair.value).isEqualTo("/mcp");
                            });
                    assertThat(log.getMDCPropertyMap()).containsEntry(CORRELATION_ID_KEY, correlationId);
                });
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

        assertThat(mcpAppender.getLogs())
                .anySatisfy(log -> {
                    assertThat(log.getMDCPropertyMap()).containsKey(CORRELATION_ID_KEY);
                    String mdcCorrelationId = log.getMDCPropertyMap().get(CORRELATION_ID_KEY);
                    assertThat(mdcCorrelationId).isNotNull();
                    // Should be a valid UUID format
                    assertThat(mdcCorrelationId).matches("^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$");

                    assertThat(log.getFormattedMessage())
                            .contains("Processing bookTicket")
                            .contains("correlationId")
                            .contains(mdcCorrelationId);
                });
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

    @Test
    void testBookTicketWithNegativeCount_returnsError() throws Exception {
        String requestId = UUID.randomUUID().toString();
        String toolName = "bookTicket";
        int count = -1;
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
                          "count": %s,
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
                """.formatted(requestId, toolName, count);

        String correlationId = UUID.randomUUID().toString();
        String actualJson = given()
                .contentType("application/json")
                .header(CORRELATION_ID_HEADER, correlationId)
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
                          "content": [
                              {
                                  "type": "text",
                                  "text": "Invalid count %s\\nInvalid count %s"
                              }
                          ],
                          "isError": true,
                          "resultType": "complete",
                          "_meta": {
                              "io.modelcontextprotocol/serverInfo": {
                                  "name": "modern-spec-mcp-server",
                                  "version": "1.0.0"
                              }
                          }
                      }
                  }
                """.formatted(requestId, count, count);

        JSONAssert.assertEquals(expectedJson, actualJson, JSONCompareMode.LENIENT);

        assertThat(mcpAppender.getLogs())
                .anySatisfy(log -> {
                    String mdcCorrelationId = log.getMDCPropertyMap().get(CORRELATION_ID_KEY);
                    assertThat(mdcCorrelationId).isEqualTo(correlationId);
                    assertThat(log.getFormattedMessage())
                            .contains("Invalid count");
                });
    }
}