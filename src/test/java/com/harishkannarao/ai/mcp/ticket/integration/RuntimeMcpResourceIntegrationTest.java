package com.harishkannarao.ai.mcp.ticket.integration;

import com.harishkannarao.ai.mcp.ticket.AbstractBaseIntegration;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class RuntimeMcpResourceIntegrationTest extends AbstractBaseIntegration {

    @Test
    void testRuntimeMcpResourceRead() {
        String requestId = UUID.randomUUID().toString();
        String resourceUri = "info://runtime";
        given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .header("Mcp-Protocol-Version", "2026-07-28")
                .header("Mcp-Method", "resources/read")
                .header("Mcp-Name", resourceUri)
                .body("""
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
                        """.formatted(requestId, resourceUri))
                .when()
                .post("/mcp")
                .then()
                .statusCode(200)
                .body("jsonrpc", equalTo("2.0"))
                .body("id", equalTo(requestId))
                .body("result.contents", notNullValue())
                .body("result.contents[0].text", containsString("Stateless HTTP MCP | Java"))
                .body("result.contents[0].uri", equalTo("info://runtime"))
                .body("result.contents[0].mimeType", equalTo("text/plain"));
    }

    @Test
    void testRuntimeMcpResourceList() {
        String requestId = UUID.randomUUID().toString();
        given()
                .contentType("application/json")
                .accept("application/json, text/event-stream")
                .header("Mcp-Protocol-Version", "2026-07-28")
                .header("Mcp-Method", "resources/list")
                .body("""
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
                        """.formatted(requestId))
                .when()
                .post("/mcp")
                .then()
                .statusCode(200)
                .body("jsonrpc", equalTo("2.0"))
                .body("id", equalTo(requestId))
                .body("result.resources", notNullValue())
                .body("result.resources[0].uri", equalTo("info://runtime"))
                .body("result.resources[0].name", equalTo("Runtime Info"))
                .body("result.resources[0].description", equalTo("Java and Spring AI runtime summary"))
                .body("result.resources[0].mimeType", equalTo("text/plain"))
                .body("result.ttlMs", equalTo(0))
                .body("result.cacheScope", equalTo("private"))
                .body("result.resultType", equalTo("complete"))
                .body("result['_meta']['io.modelcontextprotocol/serverInfo']['name']", equalTo("modern-spec-mcp-server"))
                .body("result['_meta']['io.modelcontextprotocol/serverInfo']['version']", equalTo("1.0.0"));
    }
}