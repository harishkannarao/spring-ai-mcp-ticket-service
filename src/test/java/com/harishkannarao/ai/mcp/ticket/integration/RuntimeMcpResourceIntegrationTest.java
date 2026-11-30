package com.harishkannarao.ai.mcp.ticket.integration;

import com.harishkannarao.ai.mcp.ticket.AbstractBaseIntegration;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class RuntimeMcpResourceIntegrationTest extends AbstractBaseIntegration {

    @Test
    void testRuntimeMcpResourceRead() {
        given()
            .contentType("application/json")
            .accept("application/json, text/event-stream")
            .body("""
                {
                    "jsonrpc": "2.0",
                    "id": "3496AB90-A410-44F7-ADE5-D6CE4CE5A70E",
                    "method": "resources/read",
                    "params": {
                      "uri": "info://runtime"
                    }
                }
                """)
        .when()
            .post("/mcp")
        .then()
            .statusCode(200)
            .body("jsonrpc", equalTo("2.0"))
            .body("id", equalTo("3496AB90-A410-44F7-ADE5-D6CE4CE5A70E"))
            .body("result.contents", notNullValue())
            .body("result.contents[0].text", containsString("Stateless HTTP MCP | Java"))
            .body("result.contents[0].uri", equalTo("info://runtime"))
            .body("result.contents[0].mimeType", equalTo("text/plain"));
    }
}