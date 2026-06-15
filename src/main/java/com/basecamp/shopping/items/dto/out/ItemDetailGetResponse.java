package com.basecamp.shopping.items.dto.out;

import com.basecamp.shopping.items.domain.Items;

public record ItemDetailGetResponse(
        Long itemId,
        String name,
        String description,
        Integer price,
        Integer stock
) {
    public static ItemDetailGetResponse from(Items item) {
        return new ItemDetailGetResponse(item.getId(), item.getName(), item.getDescription(), item.getPrice(), item.getStock());
    }
}
