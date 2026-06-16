package com.basecamp.shopping.items.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "items")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Items {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "price", nullable = false)
    private Integer price;

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted;

    @Builder
    public Items(String name, String description, int price, int stock) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.deleted = false;
    }

    public static Items from(String name, String description, int price, int stock) {
        return Items.builder()
                .name(name)
                .description(description)
                .price(price)
                .stock(stock)
                .build();
    }

    public void update(String name, String description, int price, int stock) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    public void delete() {
        this.deleted = true;
    }

    public void sell(Integer quantity) {
        if (quantity > this.stock) {
            throw new IllegalStateException("상품의 재고가 부족합니다.");
        }

        this.stock -= quantity;
    }
}
