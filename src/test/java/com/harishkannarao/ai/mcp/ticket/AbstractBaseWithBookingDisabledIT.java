package com.harishkannarao.ai.mcp.ticket;

import org.junit.jupiter.api.Tag;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles({"it", "it-booking-disabled"})
@Tag("booking-disabled")
public abstract class AbstractBaseWithBookingDisabledIT extends AbstractBaseIT {
}
