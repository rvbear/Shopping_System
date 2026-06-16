package com.basecamp.shopping.orders.dto.out;

import com.basecamp.shopping.orders.domain.Orders;

public record OrderDetailGetResponse(
        Long orderId,
        String itemName,
        Integer itemPrice,
        Integer quantity,
        Integer amount
) {
    public static OrderDetailGetResponse from(Orders order) {
        return new OrderDetailGetResponse(
                order.getId(),
                order.getItem().getName(),
                order.getItem().getPrice(),
                order.getQuantity(),
                order.getAmount());
    }
}
