package com.shopflow.refund;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Sends the refund email to the order's contact address. Logs it for now; the email sender plugs in here. */
@Component
public class LogRefundNotifier implements RefundNotifier {
    private static final Logger log = LoggerFactory.getLogger(LogRefundNotifier.class);

    @Override
    public void refundApproved(RefundRequest request) {
        log.info("Email for order {}: your refund of {} is approved", request.orderId(), request.amount());
    }
}
