package com.shopflow.refund;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/** Approved refunds become store credit on the customer's account; no money goes back to the card. */
@Service
public class StoreCreditService {

    private final CustomerAccounts accounts;

    public StoreCreditService(CustomerAccounts accounts) {
        this.accounts = accounts;
    }

    public BigDecimal credit(String orderId, BigDecimal amount) {
        String customerId = accounts.accountFor(orderId)
                .orElseThrow(() -> new IllegalStateException("No customer account for order " + orderId));
        return accounts.addStoreCredit(customerId, amount);
    }
}
