package com.basecamp.shopping.orders.service;

import com.basecamp.shopping.global.exception.ErrorCode;
import com.basecamp.shopping.orders.domain.Orders;
import com.basecamp.shopping.orders.repository.OrderRepository;
import jakarta.persistence.EntityNotFoundException;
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

    public List<Orders> getOrderAll() {
        return orderRepository.findAllWithItem();
    }

    public Orders getOrder(Long orderId) {
        return orderRepository.findByIdWithItem(orderId).orElseThrow(
                () -> new EntityNotFoundException(
                        ErrorCode.ORDER_NOT_FOUND.getCode()
                ));
    }
}
