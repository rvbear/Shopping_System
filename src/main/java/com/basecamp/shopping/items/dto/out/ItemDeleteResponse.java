package com.basecamp.shopping.items.dto.out;

import com.basecamp.shopping.items.domain.Items;

public record ItemDeleteResponse(
        Long itemId
) {
    public static ItemDeleteResponse from(Items item) {
        return new ItemDeleteResponse(item.getId());
    }
}
