package com.shopflow.refund;

import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class RefundService {

    static final int REFUND_WINDOW_DAYS = 30;

    private final Clock clock;

    public RefundService(Clock clock) {
        this.clock = clock;
    }

    public RefundDecision decide(RefundRequest req) {
        if (req.reason() == null) {
            return RefundDecision.REJECTED_MISSING_REASON;
        }
        if (req.reason() == RefundReason.OTHER && (req.note() == null || req.note().isBlank())) {
            return RefundDecision.REJECTED_MISSING_REASON;
        }
        long age = ChronoUnit.DAYS.between(req.orderDate(), LocalDate.now(clock));
        if (age > REFUND_WINDOW_DAYS) {
            return RefundDecision.REJECTED_WINDOW_EXPIRED;
        }
        return RefundDecision.PENDING_REVIEW;
    }
}
