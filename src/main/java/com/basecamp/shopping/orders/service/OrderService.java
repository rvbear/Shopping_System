package com.basecamp.shopping.orders.service;

import com.basecamp.shopping.items.domain.Items;
import com.basecamp.shopping.items.service.ItemQueryService;
import com.basecamp.shopping.orders.domain.Orders;
import com.basecamp.shopping.orders.dto.in.OrderCreateRequest;
import com.basecamp.shopping.orders.dto.out.OrderCreateResponse;
import com.basecamp.shopping.orders.dto.out.OrderDetailGetResponse;
import com.basecamp.shopping.orders.dto.out.OrderGetResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

        itemQueryService.sell(item.getId(), orderCreateRequest.quantity());

        Orders order = Orders.from(
                orderCreateRequest.quantity(),
                expectedAmount,
                item
        );

        orderQueryService.save(order);

        return OrderCreateResponse.from(order);
    }

    @Transactional(readOnly = true)
    public List<OrderGetResponse> getAll() {
        return orderQueryService.getOrderAll()
                .stream()
                .map(OrderGetResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderDetailGetResponse get(Long orderId) {
        Orders order = orderQueryService.getOrder(orderId);

        return OrderDetailGetResponse.from(order);
    }
}
