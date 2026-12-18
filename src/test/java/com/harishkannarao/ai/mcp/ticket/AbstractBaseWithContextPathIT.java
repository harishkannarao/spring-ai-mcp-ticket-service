package com.harishkannarao.ai.mcp.ticket;

import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.TestPropertySource;

@TestPropertySource(
        properties = {
                "server.servlet.context-path=/test-context-path"
        }
)
public abstract class AbstractBaseWithContextPathIT extends AbstractBaseIT {
}
