package com.basecamp.shopping.orders.service;

import com.basecamp.shopping.orders.domain.Orders;
import com.basecamp.shopping.orders.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderQueryService {

    private final OrderRepository orderRepository;

    public void save(Orders order) {
        orderRepository.save(order);
    }

    public List<Orders> getAll() {
        return orderRepository.findAllWithItem();
    }
}
