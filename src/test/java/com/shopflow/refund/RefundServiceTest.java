package com.shopflow.refund;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RefundServiceTest {

    private final LocalDate today = LocalDate.of(2026, 12, 1);
    private final List<String> emailed = new ArrayList<>();
    private final RefundService service = new RefundService(
            Clock.fixed(today.atStartOfDay().toInstant(ZoneOffset.UTC), ZoneOffset.UTC),
            request -> emailed.add(request.orderId() + " " + request.amount()));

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

    @Test
    void the_customer_is_emailed_when_a_refund_is_approved() {
        service.decide(new RefundRequest("o-2", new BigDecimal("500"), today, RefundReason.DAMAGED, null));
        assertEquals(List.of("o-2 500"), emailed);
    }

    @Test
    void no_email_for_requests_that_are_not_approved() {
        service.decide(new RefundRequest("o-3", new BigDecimal("500"), today.minusDays(31), RefundReason.DAMAGED, null));
        service.decide(new RefundRequest("o-4", new BigDecimal("500"), today, null, null));
        assertEquals(List.of(), emailed);
    }
}
