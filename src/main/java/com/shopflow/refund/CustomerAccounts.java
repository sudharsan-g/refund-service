package com.shopflow.refund;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/** Which customer account placed each order, and each account's store credit balance. */
@Component
public class CustomerAccounts {

    private final Map<String, String> accountByOrder = new ConcurrentHashMap<>();
    private final Map<String, BigDecimal> storeCredit = new ConcurrentHashMap<>();

    public CustomerAccounts() {
        // Demo orders: o-1001 placed by customer c-1.
        accountByOrder.put("o-1001", "c-1");
    }

    public void recordOrder(String orderId, String customerId) {
        accountByOrder.put(orderId, customerId);
    }

    public Optional<String> accountFor(String orderId) {
        return Optional.ofNullable(accountByOrder.get(orderId));
    }

    public BigDecimal addStoreCredit(String customerId, BigDecimal amount) {
        return storeCredit.merge(customerId, amount, BigDecimal::add);
    }

    public BigDecimal storeCredit(String customerId) {
        return storeCredit.getOrDefault(customerId, BigDecimal.ZERO);
    }
}
