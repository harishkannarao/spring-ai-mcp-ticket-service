package com.harishkannarao.ai.mcp.ticket;

import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles({"it", "it-booking-disabled"})
public abstract class AbstractBaseWithBookingDisabledIT extends AbstractBaseIT {
}
