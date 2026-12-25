package com.shopflow.refund;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StoreCreditServiceTest {

    private final CustomerAccounts accounts = new CustomerAccounts();
    private final StoreCreditService service = new StoreCreditService(accounts);

    @Test
    void an_approved_refund_is_added_as_store_credit() {
        accounts.recordOrder("o-7", "c-7");

        service.credit("o-7", new BigDecimal("500"));
        service.credit("o-7", new BigDecimal("250"));

        assertEquals(new BigDecimal("750"), accounts.storeCredit("c-7"));
    }
}
