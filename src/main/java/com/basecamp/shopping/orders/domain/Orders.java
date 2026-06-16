package com.basecamp.shopping.orders.domain;

import com.basecamp.shopping.items.domain.Items;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "amount", nullable = false)
    private Integer amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private Items item;

    @Builder
    public Orders(Integer quantity, Integer amount, Items item) {
        this.quantity = quantity;
        this.amount = amount;
        this.item = item;
    }

    public static Orders from(Integer quantity, Integer amount, Items item) {
        return Orders.builder()
                .quantity(quantity)
                .amount(amount)
                .item(item)
                .build();
    }
}
