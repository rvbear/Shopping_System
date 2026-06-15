package com.basecamp.shopping.items.dto.in;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ItemCreateRequest(
        @NotNull(message = "상품 이름은 필수 사항입니다.")
        String name,

        @NotNull(message = "상품 설명은 필수 사항입니다.")
        String description,

        @Min(value = 0, message = "상품 가격은 0 이상이어야 합니다.")
        int price,

        @Min(value = 1, message = "수량은 1 이상이어야 합니다.")
        int stock
) {
}
