package com.shopflow.refund;

import java.math.BigDecimal;
import java.time.LocalDate;

public record RefundRequest(String orderId, BigDecimal amount, LocalDate orderDate, RefundReason reason, String note) {
}
