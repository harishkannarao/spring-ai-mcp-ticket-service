package com.harishkannarao.ai.mcp.ticket.integration;

import com.harishkannarao.ai.mcp.ticket.AbstractBaseIntegration;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

import java.util.UUID;

import static io.restassured.RestAssured.given;

class RuntimeMcpResourceIntegrationTest extends AbstractBaseIntegration {

    @Test
    void testRuntimeMcpResourceRead() throws Exception {
        String requestId = UUID.randomUUID().toString();
        String resourceUri = "info://runtime";
        String requestJson = """
                {
                    "jsonrpc": "2.0",
                    "id": "%s",
                    "method": "resources/read",
                    "params": {
                      "uri": "%s",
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
                """.formatted(requestId, resourceUri);

        String actualJson = given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .header("Mcp-Protocol-Version", "2026-07-28")
                .header("Mcp-Method", "resources/read")
                .header("Mcp-Name", resourceUri)
                .body(requestJson)
                .when()
                .post("/mcp")
                .then()
                .statusCode(200)
                .and()
                .extract()
                .response()
                .asPrettyString();

        // Remove _meta and other fields not in expected JSON for comparison
        String expectedJson = """
                {
                     "jsonrpc": "2.0",
                     "id": "%s",
                     "result": {
                         "contents": [
                             {
                                 "uri": "info://runtime",
                                 "mimeType": "text/plain",
                                 "text": "Stateless HTTP MCP | Java 25.0.5.1+1-b635.102"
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

    @Test
    void testRuntimeMcpResourceList() throws Exception {
        String requestId = UUID.randomUUID().toString();
        String requestJson = """
                {
                    "jsonrpc": "2.0",
                    "id": "%s",
                    "method": "resources/list",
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
                .header("Mcp-Method", "resources/list")
                .body(requestJson)
                .when()
                .post("/mcp")
                .then()
                .statusCode(200)
                .and()
                .extract()
                .response()
                .asPrettyString();

        // Remove _meta and other fields not in expected JSON for comparison
        String expectedJson = """
                {
                     "jsonrpc": "2.0",
                     "id": "%s",
                     "result": {
                         "resources": [
                             {
                                 "uri": "info://runtime",
                                 "name": "Runtime Info",
                                 "description": "Java and Spring AI runtime summary",
                                 "mimeType": "text/plain"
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