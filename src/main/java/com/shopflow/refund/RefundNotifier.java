package com.shopflow.refund;

public interface RefundNotifier {
    /** Emails the customer who placed the order that their refund was approved, with the amount. */
    void refundApproved(RefundRequest request);
}
