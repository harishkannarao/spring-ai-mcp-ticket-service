package com.harishkannarao.ai.mcp.ticket;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles({"it", "it-booking-disabled"})
@Tags({
        @Tag("booking-disabled"),
        @Tag("non-default")
})
public abstract class AbstractBaseWithBookingDisabledIT extends AbstractBaseIT {
}
