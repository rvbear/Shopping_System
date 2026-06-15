package com.basecamp.shopping.items.dto.out;

import com.basecamp.shopping.items.domain.Items;

public record ItemUpdateResponse(
        Long itemId
) {

    public static ItemUpdateResponse from(Items items) {
        return new ItemUpdateResponse(items.getId());
    }
}
