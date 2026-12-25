package com.shopflow.refund;

public enum RefundDecision {
    APPROVED_INSTANT,
    PENDING_REVIEW,
    REJECTED_WINDOW_EXPIRED,
    REJECTED_MISSING_REASON
}
