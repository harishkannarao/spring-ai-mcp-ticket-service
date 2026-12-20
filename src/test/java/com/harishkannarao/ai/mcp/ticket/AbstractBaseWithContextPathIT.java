package com.harishkannarao.ai.mcp.ticket;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles({"it", "it-context-path"})
@Tags({
        @Tag("with-context-path"),
        @Tag("non-default")
})
public abstract class AbstractBaseWithContextPathIT extends AbstractBaseIT {
}
