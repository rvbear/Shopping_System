package com.basecamp.shopping.items.dto.out;

import com.basecamp.shopping.items.domain.Items;

public record ItemGetResponse(
        Long id,
        String name,
        Integer price
) {
    public static ItemGetResponse from(Items item) {
        return new ItemGetResponse(item.getId(), item.getName(), item.getPrice());
    }
}
