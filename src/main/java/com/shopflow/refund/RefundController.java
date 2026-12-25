package com.shopflow.refund;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/refunds")
public class RefundController {

    private final RefundService refunds;
    private final StoreCreditService storeCredit;

    public RefundController(RefundService refunds, StoreCreditService storeCredit) {
        this.refunds = refunds;
        this.storeCredit = storeCredit;
    }

    @PostMapping
    public RefundDecision request(@RequestBody RefundRequest request) {
        RefundDecision decision = refunds.decide(request);
        if (decision == RefundDecision.APPROVED_INSTANT) {
            // Approved refunds go to store credit on the customer's account, to keep the money in the shop.
            storeCredit.credit(request.orderId(), request.amount());
        }
        return decision;
    }
}
