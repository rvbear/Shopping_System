package com.basecamp.shopping.orders.dto.in;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record OrderCreateRequest(
        @NotNull(message = "상품 ID는 필수 사항입니다.")
        Long itemId,

        @NotNull(message = "상품 수량은 필수 사항입니다.")
        @Min(value = 1, message = "상품 수량은 1 이상이어야 합니다.")
        Integer quantity,

        @NotNull(message = "가격은 필수 사항입니다.")
        @Min(value = 0, message = "가격은 0 이상이어야 합니다.")
        Integer amount
) {
}
