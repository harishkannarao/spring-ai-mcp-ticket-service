package com.harishkannarao.ai.mcp.ticket.integration;

import com.harishkannarao.ai.mcp.ticket.AbstractBaseIT;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import static io.restassured.RestAssured.given;

class McpToolListIT extends AbstractBaseIT {

    @Test
    void testRuntimeMcpToolList() throws Exception {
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
                .readString(Paths.get("src/test/resources/test_data/expected-tool-list-response.json"))
                .formatted(requestId);

        JSONAssert.assertEquals(expectedJson, actualJson, JSONCompareMode.NON_EXTENSIBLE);
    }
}