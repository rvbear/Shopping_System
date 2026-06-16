package com.basecamp.shopping.orders.service;

import com.basecamp.shopping.items.domain.Items;
import com.basecamp.shopping.items.service.ItemQueryService;
import com.basecamp.shopping.orders.domain.Orders;
import com.basecamp.shopping.orders.dto.in.OrderCreateRequest;
import com.basecamp.shopping.orders.dto.out.OrderCreateResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final ItemQueryService itemQueryService;
    private final OrderQueryService orderQueryService;

    @Transactional
    public OrderCreateResponse create(OrderCreateRequest orderCreateRequest) {
        Items item = itemQueryService.getItem(orderCreateRequest.itemId());

        int expectedAmount = item.getPrice() * orderCreateRequest.quantity();

        if (expectedAmount != orderCreateRequest.amount()) {
            throw new IllegalArgumentException("주문 금액이 올바르지 않습니다.");
        }

        item.sell(orderCreateRequest.quantity());

        Orders order = Orders.from(
                orderCreateRequest.quantity(),
                expectedAmount,
                item
        );

        orderQueryService.save(order);

        return OrderCreateResponse.from(order);
    }
}
