package com.basecamp.shopping.orders.dto.out;

import com.basecamp.shopping.orders.domain.Orders;

public record OrderGetResponse(
        Long orderId,
        String itemName,
        Integer amount
) {
    public static OrderGetResponse from(Orders order) {
        return new OrderGetResponse(order.getId(), order.getItem().getName(), order.getAmount());
    }
}
