package com.basecamp.shopping.items.dto.out;

import com.basecamp.shopping.items.domain.Items;

public record ItemCreateResponse(
        Long itemId
) {

    public static ItemCreateResponse from(Items items) {
        return new ItemCreateResponse(items.getId());
    }
}
