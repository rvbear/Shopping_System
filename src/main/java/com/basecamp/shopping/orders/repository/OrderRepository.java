package com.basecamp.shopping.orders.repository;

import com.basecamp.shopping.orders.domain.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Long> {
    @Query("""
        select o
        from Orders o
        join fetch o.item
    """)
    List<Orders> findAllWithItem();
}
