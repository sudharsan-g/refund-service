package com.shopflow.refund;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RefundServiceTest {

    private final LocalDate today = LocalDate.of(2026, 12, 1);
    private final RefundService service = new RefundService(
            Clock.fixed(today.atStartOfDay().toInstant(ZoneOffset.UTC), ZoneOffset.UTC));

    @Test
    void refunds_outside_the_window_are_rejected() {
        assertEquals(RefundDecision.REJECTED_WINDOW_EXPIRED,
                service.decide(new RefundRequest("o-1", new BigDecimal("500"), today.minusDays(16))));
        assertEquals(RefundDecision.PENDING_REVIEW,
                service.decide(new RefundRequest("o-1", new BigDecimal("500"), today.minusDays(15))));
    }
}
