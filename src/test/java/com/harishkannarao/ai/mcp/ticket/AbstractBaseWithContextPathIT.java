package com.harishkannarao.ai.mcp.ticket;

import org.junit.jupiter.api.Tag;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles({"it", "it-context-path"})
@Tag("with-context-path")
public abstract class AbstractBaseWithContextPathIT extends AbstractBaseIT {
}
