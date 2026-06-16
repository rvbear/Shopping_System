package com.basecamp.shopping.orders.dto.out;

import com.basecamp.shopping.orders.domain.Orders;

public record OrderCreateResponse(
        Long orderId
) {
    public static OrderCreateResponse from(Orders order) {
        return new OrderCreateResponse(order.getId());
    }
}
