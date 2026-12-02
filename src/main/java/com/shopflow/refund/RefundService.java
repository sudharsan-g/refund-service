package com.shopflow.refund;

import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class RefundService {

    static final int REFUND_WINDOW_DAYS = 15;

    private final Clock clock;

    public RefundService(Clock clock) {
        this.clock = clock;
    }

    public RefundDecision decide(RefundRequest req) {
        long age = ChronoUnit.DAYS.between(req.orderDate(), LocalDate.now(clock));
        if (age > REFUND_WINDOW_DAYS) {
            return RefundDecision.REJECTED_WINDOW_EXPIRED;
        }
        return RefundDecision.PENDING_REVIEW;
    }
}
