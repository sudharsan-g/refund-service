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
        assertEquals(RefundDecision.REJECTED_WINDOW_EXPIRED, service.decide(
                new RefundRequest("o-1", new BigDecimal("500"), today.minusDays(31), RefundReason.DAMAGED, null)));
        assertEquals(RefundDecision.PENDING_REVIEW, service.decide(
                new RefundRequest("o-1", new BigDecimal("5000"), today.minusDays(30), RefundReason.DAMAGED, null)));
    }

    @Test
    void a_reason_is_required_and_other_needs_a_note() {
        assertEquals(RefundDecision.REJECTED_MISSING_REASON, service.decide(
                new RefundRequest("o-1", new BigDecimal("500"), today, null, null)));
        assertEquals(RefundDecision.REJECTED_MISSING_REASON, service.decide(
                new RefundRequest("o-1", new BigDecimal("500"), today, RefundReason.OTHER, " ")));
    }

    @Test
    void refunds_under_2000_are_approved_instantly() {
        assertEquals(RefundDecision.APPROVED_INSTANT, service.decide(
                new RefundRequest("o-1", new BigDecimal("1999"), today, RefundReason.DAMAGED, null)));
        assertEquals(RefundDecision.PENDING_REVIEW, service.decide(
                new RefundRequest("o-1", new BigDecimal("2000"), today, RefundReason.DAMAGED, null)));
    }
}
