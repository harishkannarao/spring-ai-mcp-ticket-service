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
        given()
            .contentType("application/json")
            .accept("application/json, text/event-stream")
            .body("""
                {
                    "jsonrpc": "2.0",
                    "id": "%s",
                    "method": "resources/read",
                    "params": {
                      "uri": "info://runtime"
                    }
                }
                """.formatted(requestId))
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
}