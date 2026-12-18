package com.harishkannarao.ai.mcp.ticket;

import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

public abstract class AbstractBaseWithContextPathIT extends AbstractBaseIT {
    public static final String CONTEXT_PATH = "/test-context-path";

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("server.servlet.context-path", () -> CONTEXT_PATH);
    }
}
