# refund-service

Decides whether a refund request is allowed and whether it needs review.

`POST /refunds` with `{ "orderId": "o-1", "amount": 1500, "orderDate": "2026-11-20" }`
